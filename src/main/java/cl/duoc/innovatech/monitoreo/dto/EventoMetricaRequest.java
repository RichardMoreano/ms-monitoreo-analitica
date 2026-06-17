package cl.duoc.innovatech.monitoreo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EventoMetricaRequest {
    @NotBlank(message = "El tipo de evento es obligatorio")
    private String tipoEvento;
    @NotBlank(message = "El componente es obligatorio")
    private String componente;
    private String descripcion;
    private Long duracionMs;
    private Long usuarioId;
}