package cl.duoc.innovatech.monitoreo.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO de entrada que representa un evento de métrica enviado al microservicio de monitoreo.
 * Los nombres y comentarios están en español.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventoMetricaRequest {

    private String tipoEvento; // INFO, ERROR, PERFORMANCE
    private String componente; // BFF, GATEWAY, MS
    private String descripcion; // Descripción del evento
    private Long duracionMs; // Duración en milisegundos
    private Long usuarioId; // Id del usuario extraído de X-User-Id
    private LocalDateTime fechaRegistro; // Fecha y hora del evento
}
