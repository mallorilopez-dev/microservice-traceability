package co.com.pragma.infrastructure.out.mongo.adapter;

import co.com.pragma.domain.model.TraceabilityModel;
import co.com.pragma.domain.spi.ITraceabilityPersistencePort;
import co.com.pragma.infrastructure.out.mongo.entity.TraceabilityEntity;
import co.com.pragma.infrastructure.out.mongo.mapper.ITraceabilityEntityMapper;
import co.com.pragma.infrastructure.out.mongo.repository.ITraceabilityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class TraceabilityMongoAdapter implements ITraceabilityPersistencePort {

    private final ITraceabilityRepository repository;
    private final ITraceabilityEntityMapper mapper;

    @Override
    public TraceabilityModel save(TraceabilityModel model) {
        TraceabilityEntity entity = mapper.toEntity(model);
        return mapper.toModel(repository.save(entity));
    }

    @Override
    public List<TraceabilityModel> getTraceabilityByOrderId(Long orderId) {
        return repository.findByOrderId(orderId).stream()
                .map(mapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public List<TraceabilityModel> getAllByRestaurantId(Long restaurantId) {
        return repository.findAllByRestaurantId(restaurantId).stream()
                .map(mapper::toModel)
                .collect(Collectors.toList());
    }
}
