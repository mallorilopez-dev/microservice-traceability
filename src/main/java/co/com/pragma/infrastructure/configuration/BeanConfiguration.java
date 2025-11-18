package co.com.pragma.infrastructure.configuration;

import co.com.pragma.domain.api.IRestaurantEfficiencyServicePort;
import co.com.pragma.domain.api.ITraceabilityServicePort;
import co.com.pragma.domain.spi.ITraceabilityPersistencePort;
import co.com.pragma.domain.usecase.RestaurantEfficiencyUseCase;
import co.com.pragma.domain.usecase.TraceabilityUseCase;
import co.com.pragma.infrastructure.out.mongo.adapter.TraceabilityMongoAdapter;
import co.com.pragma.infrastructure.out.mongo.mapper.ITraceabilityEntityMapper;
import co.com.pragma.infrastructure.out.mongo.repository.ITraceabilityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final ITraceabilityRepository traceabilityRepository;
    private final ITraceabilityEntityMapper traceabilityEntityMapper;

    @Bean
    public ITraceabilityPersistencePort traceabilityPersistencePort() {
        return new TraceabilityMongoAdapter(traceabilityRepository, traceabilityEntityMapper);
    }

    @Bean
    public ITraceabilityServicePort traceabilityServicePort() {
        return new TraceabilityUseCase(traceabilityPersistencePort());
    }

    @Bean
    public IRestaurantEfficiencyServicePort restaurantEfficiencyServicePort() {
        return new RestaurantEfficiencyUseCase(traceabilityPersistencePort());
    }
}