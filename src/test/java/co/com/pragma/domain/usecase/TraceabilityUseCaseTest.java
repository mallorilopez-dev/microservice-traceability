package co.com.pragma.domain.usecase;

import co.com.pragma.domain.exception.DomainErrorMessages;
import co.com.pragma.domain.exception.DomainException;
import co.com.pragma.domain.model.TraceabilityModel;
import co.com.pragma.domain.spi.ITraceabilityPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TraceabilityUseCaseTest {

    @Mock
    private ITraceabilityPersistencePort persistencePort;

    private TraceabilityUseCase traceabilityUseCase;

    @BeforeEach
    void setUp() {
        traceabilityUseCase = new TraceabilityUseCase(persistencePort);
    }

    @Test
    void shouldSaveTraceSuccessfully() {
        TraceabilityModel trace = new TraceabilityModel();
        trace.setOrderId(1L);
        trace.setCustomerId(10L);

        traceabilityUseCase.saveTrace(trace);

        verify(persistencePort, times(1)).save(trace);
    }

    @Test
    void shouldGetHistorySuccessfullyWhenUserIsOwner() {
        Long orderId = 1L;
        Long customerId = 10L;

        TraceabilityModel traceItem = new TraceabilityModel();
        traceItem.setOrderId(orderId);
        traceItem.setCustomerId(customerId);

        List<TraceabilityModel> history = List.of(traceItem);

        when(persistencePort.getTraceabilityByOrderId(orderId)).thenReturn(history);

        List<TraceabilityModel> result = traceabilityUseCase.getHistory(orderId, customerId);

        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals(customerId, result.get(0).getCustomerId());

        verify(persistencePort).getTraceabilityByOrderId(orderId);
    }

    @Test
    void shouldReturnEmptyListIfNoHistoryFound() {
        Long orderId = 99L;
        Long customerId = 10L;

        when(persistencePort.getTraceabilityByOrderId(orderId)).thenReturn(Collections.emptyList());

        List<TraceabilityModel> result = traceabilityUseCase.getHistory(orderId, customerId);

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(persistencePort).getTraceabilityByOrderId(orderId);
    }

    @Test
    void shouldThrowExceptionWhenUserIsNotOwnerOfHistory() {
        Long orderId = 1L;
        Long realOwnerId = 10L;
        Long impostorId = 99L;

        TraceabilityModel traceItem = new TraceabilityModel();
        traceItem.setOrderId(orderId);
        traceItem.setCustomerId(realOwnerId);

        List<TraceabilityModel> history = List.of(traceItem);

        when(persistencePort.getTraceabilityByOrderId(orderId)).thenReturn(history);

        DomainException ex = assertThrows(DomainException.class, () -> {
            traceabilityUseCase.getHistory(orderId, impostorId);
        });

        assertEquals(DomainErrorMessages.USER_NOT_OWNER_OF_ORDER_HISTORY.getMessage(), ex.getMessage());

        verify(persistencePort).getTraceabilityByOrderId(orderId);
    }
}