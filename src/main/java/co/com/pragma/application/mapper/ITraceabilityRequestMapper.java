package co.com.pragma.application.mapper;

import co.com.pragma.application.dto.request.TraceabilityRequestDto;
import co.com.pragma.domain.model.TraceabilityModel;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ITraceabilityRequestMapper {
    TraceabilityModel toModel(TraceabilityRequestDto traceabilityRequestDto);
}
