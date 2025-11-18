package co.com.pragma.infrastructure.input.rest;

import co.com.pragma.application.dto.request.TraceabilityRequestDto;
import co.com.pragma.application.dto.response.EmployeeRankingResponseDto;
import co.com.pragma.application.dto.response.OrderEfficiencyResponseDto;
import co.com.pragma.application.dto.response.TraceabilityResponseDto;
import co.com.pragma.application.handler.ITraceabilityHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class TraceabilityRestController {

    private final ITraceabilityHandler handler;

    @Operation(summary = "Registrar una nueva traza de pedido (Uso Interno)",
            description = "Este endpoint es llamado automáticamente por el microservicio de 'Food Court' cada vez que un pedido cambia de estado. Guarda el registro histórico en MongoDB.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Registro de trazabilidad guardado exitosamente",
                    content = @Content
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado (Token inválido)",
                    content = @Content(schema = @Schema(implementation = Map.class))
            ),
            @ApiResponse(responseCode = "400", description = "Datos de la traza inválidos o incompletos",
                    content = @Content(schema = @Schema(implementation = Map.class))
            )
    })
    @PostMapping("/traceability")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> saveTrace(@RequestBody TraceabilityRequestDto dto) {
        handler.saveTrace(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @Operation(summary = "Obtener historial de cambios de un pedido",
            description = "Permite a un cliente visualizar la trazabilidad (cambios de estado) de uno de sus pedidos. Incluye fechas y estados (Anterior -> Nuevo).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historial recuperado exitosamente",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = TraceabilityResponseDto.class)))
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado",
                    content = @Content(schema = @Schema(implementation = Map.class))
            ),
            @ApiResponse(responseCode = "403", description = "Acceso denegado. Puede ocurrir si el usuario no tiene rol 'CLIENTE' o si intenta ver un pedido que no le pertenece.",
                    content = @Content(schema = @Schema(implementation = Map.class))
            )
    })
    @GetMapping("/traceability/order/{orderId}")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<List<TraceabilityResponseDto>> getHistory(@PathVariable Long orderId) {
        return ResponseEntity.ok(handler.getHistory(orderId));
    }

    @Operation(summary = "Obtener tiempos de duración por pedido",
            description = "Calcula la eficiencia de cada pedido finalizado de un restaurante específico. Retorna una lista con el ID del pedido y la duración total en minutos (desde estado PENDIENTE hasta ENTREGADO).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cálculo de eficiencia realizado exitosamente",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = OrderEfficiencyResponseDto.class)))
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado",
                    content = @Content(schema = @Schema(implementation = Map.class))
            ),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (El usuario no tiene rol 'PROPIETARIO')",
                    content = @Content(schema = @Schema(implementation = Map.class))
            )
    })
    @GetMapping("/efficiency/orders/{restaurantId}")
    @PreAuthorize("hasRole('PROPIETARIO')")
    public ResponseEntity<List<OrderEfficiencyResponseDto>> getOrdersEfficiency(
            @Parameter(description = "ID del restaurante a consultar", required = true, example = "5")
            @PathVariable Long restaurantId) {

        return ResponseEntity.ok(handler.getOrdersEfficiency(restaurantId));
    }


    @Operation(summary = "Obtener ranking de desempeño de empleados",
            description = "Genera un ranking de empleados basado en el tiempo promedio que tardan en procesar los pedidos. La lista está ordenada de menor tiempo (más eficiente) a mayor tiempo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ranking generado exitosamente",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = EmployeeRankingResponseDto.class)))
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado",
                    content = @Content(schema = @Schema(implementation = Map.class))
            ),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (El usuario no tiene rol 'PROPIETARIO')",
                    content = @Content(schema = @Schema(implementation = Map.class))
            )
    })
    @GetMapping("/efficiency/ranking/{restaurantId}")
    @PreAuthorize("hasRole('PROPIETARIO')")
    public ResponseEntity<List<EmployeeRankingResponseDto>> getEmployeeRanking(
            @Parameter(description = "ID del restaurante a consultar", required = true, example = "5")
            @PathVariable Long restaurantId) {

        return ResponseEntity.ok(handler.getEmployeeRanking(restaurantId));
    }
}
