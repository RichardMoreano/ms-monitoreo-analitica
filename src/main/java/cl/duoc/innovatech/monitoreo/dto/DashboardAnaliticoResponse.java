package cl.duoc.innovatech.monitoreo.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class DashboardAnaliticoResponse {
    private long totalEventos;
    private long totalErrores;
    private double promedioLatenciaMs;
    List<MetricaResumenResponse> ultimosEventos;
}