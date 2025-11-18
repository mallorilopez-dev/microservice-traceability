package co.com.pragma.domain.api;

import co.com.pragma.application.dto.response.EmployeeRankingResponseDto;
import co.com.pragma.application.dto.response.OrderEfficiencyResponseDto;

import java.util.List;

public interface IRestaurantEfficiencyServicePort {
    List<OrderEfficiencyResponseDto> getOrdersEfficiency(Long restaurantId);
    List<EmployeeRankingResponseDto> getEmployeeRanking(Long restaurantId);
}
