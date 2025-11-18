package co.com.pragma.infrastructure.out.mongo.repository;

import co.com.pragma.infrastructure.out.mongo.entity.TraceabilityEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ITraceabilityRepository extends MongoRepository<TraceabilityEntity, String> {

    List<TraceabilityEntity> findByOrderId(Long orderId);
    List<TraceabilityEntity> findAllByRestaurantId(Long restaurantId);
}
