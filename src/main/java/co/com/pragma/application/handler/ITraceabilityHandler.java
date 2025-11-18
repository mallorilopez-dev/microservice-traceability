package co.com.pragma.application.handler;

import co.com.pragma.application.dto.request.TraceabilityRequestDto;
import co.com.pragma.application.dto.response.EmployeeRankingResponseDto;
import co.com.pragma.application.dto.response.OrderEfficiencyResponseDto;
import co.com.pragma.application.dto.response.TraceabilityResponseDto;

import java.util.List;

public interface ITraceabilityHandler {
    void saveTrace (TraceabilityRequestDto traceabilityRequestDto);
    List<TraceabilityResponseDto> getHistory(Long orderId);
    List<OrderEfficiencyResponseDto> getOrdersEfficiency(Long restaurantId);
    List<EmployeeRankingResponseDto> getEmployeeRanking(Long restaurantId);
}
