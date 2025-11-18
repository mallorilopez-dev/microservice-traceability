package co.com.pragma.domain.usecase;

import co.com.pragma.application.dto.response.EmployeeRankingResponseDto;
import co.com.pragma.application.dto.response.OrderEfficiencyResponseDto;
import co.com.pragma.domain.api.IRestaurantEfficiencyServicePort;
import co.com.pragma.domain.model.TraceabilityModel;
import co.com.pragma.domain.spi.ITraceabilityPersistencePort;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class RestaurantEfficiencyUseCase implements IRestaurantEfficiencyServicePort {

    private final ITraceabilityPersistencePort iTraceabilityPersistencePort;

    public RestaurantEfficiencyUseCase(ITraceabilityPersistencePort iTraceabilityPersistencePort) {
        this.iTraceabilityPersistencePort = iTraceabilityPersistencePort;
    }

    @Override
    public List<OrderEfficiencyResponseDto> getOrdersEfficiency(Long restaurantId) {
        List<TraceabilityModel> allTraces = iTraceabilityPersistencePort.getAllByRestaurantId(restaurantId);

        Map<Long, List<TraceabilityModel>> tracesByOrder = allTraces.stream()
                .collect(Collectors.groupingBy(TraceabilityModel::getOrderId));

        List<OrderEfficiencyResponseDto> efficiencyList = new ArrayList<>();

        tracesByOrder.forEach((orderId, traces) -> {
            LocalDateTime startTime = findDateByStatus(traces, "PENDIENTE");
            LocalDateTime endTime = findDateByStatus(traces, "ENTREGADO");

            if (startTime != null && endTime != null) {
                long duration = Duration.between(startTime, endTime).toMinutes();
                efficiencyList.add(new OrderEfficiencyResponseDto(orderId, duration));
            }
        });

        return efficiencyList;
    }

    @Override
    public List<EmployeeRankingResponseDto> getEmployeeRanking(Long restaurantId) {
        List<OrderEfficiencyResponseDto> ordersEfficiency = getOrdersEfficiency(restaurantId);

        List<TraceabilityModel> allTraces = iTraceabilityPersistencePort.getAllByRestaurantId(restaurantId);

        Map<Long, Long> employeeByOrder = new HashMap<>();
        for (TraceabilityModel trace : allTraces) {
            if (trace.getEmployeeId() != null) {
                employeeByOrder.put(trace.getOrderId(), trace.getEmployeeId());
            }
        }

        Map<Long, List<Long>> durationsByEmployee = new HashMap<>();

        for (OrderEfficiencyResponseDto orderMetrics : ordersEfficiency) {
            Long employeeId = employeeByOrder.get(orderMetrics.getOrderId());

            if (employeeId != null) {
                durationsByEmployee.computeIfAbsent(employeeId, k -> new ArrayList<>())
                        .add(orderMetrics.getDurationInMinutes());
            }
        }

        return durationsByEmployee.entrySet().stream()
                .map(entry -> {
                    Long empId = entry.getKey();
                    List<Long> durations = entry.getValue();
                    double average = durations.stream().mapToLong(val -> val).average().orElse(0.0);
                    return new EmployeeRankingResponseDto(empId, average);
                })
                .sorted(Comparator.comparingDouble(EmployeeRankingResponseDto::getAverageDurationInMinutes))
                .collect(Collectors.toList());
    }

    private LocalDateTime findDateByStatus(List<TraceabilityModel> traces, String status) {
        return traces.stream()
                .filter(t -> t.getNewStatus().equalsIgnoreCase(status))
                .findFirst()
                .map(TraceabilityModel::getDate)
                .orElse(null);
    }
}
