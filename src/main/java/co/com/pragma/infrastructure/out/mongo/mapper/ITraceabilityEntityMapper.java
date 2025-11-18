package co.com.pragma.infrastructure.out.mongo.mapper;

import co.com.pragma.domain.model.TraceabilityModel;
import co.com.pragma.infrastructure.out.mongo.entity.TraceabilityEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ITraceabilityEntityMapper {

    TraceabilityEntity toEntity(TraceabilityModel traceabilityModel);

    TraceabilityModel toModel(TraceabilityEntity traceabilityEntity);
}
