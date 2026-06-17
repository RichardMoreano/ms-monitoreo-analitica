package cl.duoc.innovatech.monitoreo.service.impl;

import cl.duoc.innovatech.monitoreo.dto.DashboardAnaliticoResponse;
import cl.duoc.innovatech.monitoreo.dto.EventoMetricaRequest;
import cl.duoc.innovatech.monitoreo.dto.MetricaResumenResponse;
import cl.duoc.innovatech.monitoreo.model.Metrica;
import cl.duoc.innovatech.monitoreo.repository.MetricaRepository;
import cl.duoc.innovatech.monitoreo.service.MonitoreoService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MonitoreoServiceImpl implements MonitoreoService {

    private final MetricaRepository metricaRepository;

    public MonitoreoServiceImpl(MetricaRepository metricaRepository) {
        this.metricaRepository = metricaRepository;
    }

    @Override
    public MetricaResumenResponse registrarEvento(EventoMetricaRequest request) {
        Metrica metrica = Metrica.builder()
                .tipoEvento(request.getTipoEvento())
                .componente(request.getComponente())
                .descripcion(request.getDescripcion())
                .duracionMs(request.getDuracionMs())
                .usuarioId(request.getUsuarioId())
                .fechaRegistro(LocalDateTime.now())
                .build();
        return mapToResponse(metricaRepository.save(metrica));
    }

    @Override
    public DashboardAnaliticoResponse calcularDashboard() {
        List<MetricaResumenResponse> ultimos = metricaRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getFechaRegistro().compareTo(a.getFechaRegistro()))
                .limit(10)
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return DashboardAnaliticoResponse.builder()
                .totalEventos(metricaRepository.count())
                .totalErrores(metricaRepository.countByTipoEvento("ERROR"))
                .promedioLatenciaMs(metricaRepository.obtenerPromedioDuracionPerformance())
                .ultimosEventos(ultimos)
                .build();
    }

    @Override
    public List<MetricaResumenResponse> obtenerTodos() {
        return metricaRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    private MetricaResumenResponse mapToResponse(Metrica m) {
        MetricaResumenResponse r = new MetricaResumenResponse();
        r.setId(m.getId());
        r.setTipoEvento(m.getTipoEvento());
        r.setComponente(m.getComponente());
        r.setDescripcion(m.getDescripcion());
        r.setDuracionMs(m.getDuracionMs());
        r.setUsuarioId(m.getUsuarioId());
        r.setFechaRegistro(m.getFechaRegistro());
        return r;
    }
}