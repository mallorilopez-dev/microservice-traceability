package co.com.pragma.application.mapper;

import co.com.pragma.application.dto.response.TraceabilityResponseDto;
import co.com.pragma.domain.model.TraceabilityModel;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ITraceabilityResponseMapper {

    TraceabilityResponseDto toResponse(TraceabilityModel model);

    List<TraceabilityResponseDto> toResponseList(List<TraceabilityModel> models);

}
