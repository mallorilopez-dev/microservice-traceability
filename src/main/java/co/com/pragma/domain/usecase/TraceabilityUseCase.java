package co.com.pragma.domain.usecase;

import co.com.pragma.domain.api.ITraceabilityServicePort;
import co.com.pragma.domain.exception.DomainErrorMessages;
import co.com.pragma.domain.model.TraceabilityModel;
import co.com.pragma.domain.spi.ITraceabilityPersistencePort;
import co.com.pragma.domain.exception.DomainException;

import java.util.List;

public class TraceabilityUseCase implements ITraceabilityServicePort {

    private final ITraceabilityPersistencePort persistencePort;

    public TraceabilityUseCase(ITraceabilityPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    @Override
    public void saveTrace(TraceabilityModel trace) {
        persistencePort.save(trace);
    }

    @Override
    public List<TraceabilityModel> getHistory(Long orderId, Long customerId) {
        List<TraceabilityModel> history = persistencePort.getTraceabilityByOrderId(orderId);

        if (!history.isEmpty()) {
            Long ownerId = history.get(0).getCustomerId();

            if (!ownerId.equals(customerId)) {
                throw new DomainException(DomainErrorMessages.USER_NOT_OWNER_OF_ORDER_HISTORY);
            }
        }
        return history;
    }
}
