package cl.duoc.innovatech.monitoreo.service;

import cl.duoc.innovatech.monitoreo.dto.DashboardAnaliticoResponse;
import cl.duoc.innovatech.monitoreo.dto.EventoMetricaRequest;
import cl.duoc.innovatech.monitoreo.dto.MetricaResumenResponse;
import java.util.List;

public interface MonitoreoService {
    MetricaResumenResponse registrarEvento(EventoMetricaRequest request);
    DashboardAnaliticoResponse calcularDashboard();
    List<MetricaResumenResponse> obtenerTodos();
}