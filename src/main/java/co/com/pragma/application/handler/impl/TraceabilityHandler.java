package co.com.pragma.application.handler.impl;

import co.com.pragma.application.dto.request.TraceabilityRequestDto;
import co.com.pragma.application.dto.response.EmployeeRankingResponseDto;
import co.com.pragma.application.dto.response.OrderEfficiencyResponseDto;
import co.com.pragma.application.dto.response.TraceabilityResponseDto;
import co.com.pragma.application.handler.ITraceabilityHandler;
import co.com.pragma.application.mapper.ITraceabilityRequestMapper;
import co.com.pragma.application.mapper.ITraceabilityResponseMapper;
import co.com.pragma.domain.api.IRestaurantEfficiencyServicePort;
import co.com.pragma.domain.api.ITraceabilityServicePort;
import co.com.pragma.domain.model.TraceabilityModel;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TraceabilityHandler implements ITraceabilityHandler {

    private final ITraceabilityServicePort iTraceabilityServicePort;
    private final IRestaurantEfficiencyServicePort efficiencyServicePort;
    private final ITraceabilityRequestMapper iTraceabilityRequestMapper;
    private final ITraceabilityResponseMapper iTraceabilityResponseMapper;

    @Override
    public void saveTrace(TraceabilityRequestDto traceabilityRequestDto) {
        TraceabilityModel traceModel = iTraceabilityRequestMapper.toModel(traceabilityRequestDto);
        iTraceabilityServicePort.saveTrace(traceModel);
    }

    @Override
    public List<TraceabilityResponseDto> getHistory(Long orderId) {
        Long customerIdFromToken = getUserIdFromToken();
        List<TraceabilityModel> historyModels = iTraceabilityServicePort.getHistory(orderId, customerIdFromToken);
        return iTraceabilityResponseMapper.toResponseList(historyModels);
    }

    @Override
    public List<OrderEfficiencyResponseDto> getOrdersEfficiency(Long restaurantId) {
        return efficiencyServicePort.getOrdersEfficiency(restaurantId);
    }

    @Override
    public List<EmployeeRankingResponseDto> getEmployeeRanking(Long restaurantId) {
        return efficiencyServicePort.getEmployeeRanking(restaurantId);
    }

    private Long getUserIdFromToken() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getPrincipal())) {
            throw new IllegalStateException("Usuario no autenticado");
        }

        Object principal = authentication.getPrincipal();

        if (!(principal instanceof Long)) {
            throw new IllegalStateException("El 'principal' de autenticación no es de tipo Long.");
        }

        return (Long) principal;
    }
}
