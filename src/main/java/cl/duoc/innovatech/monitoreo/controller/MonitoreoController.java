package cl.duoc.innovatech.monitoreo.controller;

import cl.duoc.innovatech.monitoreo.dto.DashboardAnaliticoResponse;
import cl.duoc.innovatech.monitoreo.dto.EventoMetricaRequest;
import cl.duoc.innovatech.monitoreo.dto.MetricaResumenResponse;
import cl.duoc.innovatech.monitoreo.service.MonitoreoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v2/monitoreo")
public class MonitoreoController {

    private final MonitoreoService monitoreoService;

    public MonitoreoController(MonitoreoService monitoreoService) {
        this.monitoreoService = monitoreoService;
    }

    @PostMapping("/eventos")
    public ResponseEntity<MetricaResumenResponse> registrarEvento(@Valid @RequestBody EventoMetricaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(monitoreoService.registrarEvento(request));
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardAnaliticoResponse> obtenerDashboard() {
        return ResponseEntity.ok(monitoreoService.calcularDashboard());
    }

    @GetMapping("/eventos")
    public ResponseEntity<List<MetricaResumenResponse>> obtenerTodos() {
        return ResponseEntity.ok(monitoreoService.obtenerTodos());
    }
}