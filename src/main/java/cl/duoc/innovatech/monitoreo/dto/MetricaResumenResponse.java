package cl.duoc.innovatech.monitoreo.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO de salida que resume la métrica registrada para consumo por el frontend u otros servicios.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetricaResumenResponse {

    private Long id;
    private String tipoEvento;
    private String componente;
    private String descripcion;
    private Long duracionMs;
    private Long usuarioId;
    private LocalDateTime fechaRegistro;
}
