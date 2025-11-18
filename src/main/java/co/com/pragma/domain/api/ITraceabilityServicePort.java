package co.com.pragma.domain.api;

import co.com.pragma.domain.model.TraceabilityModel;

import java.util.List;

public interface ITraceabilityServicePort {
    void saveTrace(TraceabilityModel trace);
    List<TraceabilityModel> getHistory(Long orderId, Long customerId);
}
