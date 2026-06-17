package cl.duoc.innovatech.monitoreo.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MetricaResumenResponse {
    private Long id;
    private String tipoEvento;
    private String componente;
    private String descripcion;
    private Long duracionMs;
    private Long usuarioId;
    private LocalDateTime fechaRegistro;
}