package co.com.pragma.domain.spi;

import co.com.pragma.domain.model.TraceabilityModel;

import java.util.List;

public interface ITraceabilityPersistencePort {
    TraceabilityModel save(TraceabilityModel model);
    List<TraceabilityModel> getTraceabilityByOrderId(Long orderId);
    List<TraceabilityModel> getAllByRestaurantId(Long restaurantId);



}
