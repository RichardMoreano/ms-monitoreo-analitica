package cl.duoc.innovatech.monitoreo.infrastructure.controller;

import cl.duoc.innovatech.monitoreo.application.dto.DashboardAnaliticoResponse;
import cl.duoc.innovatech.monitoreo.application.service.MonitoreoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador que expone endpoints analíticos para el dashboard de monitoreo.
 * Todos los nombres y comentarios en español.
 */
@RestController
@RequestMapping("/api/monitoreo")
public class MonitoreoController {

    private final MonitoreoService monitoreoService;

    @Autowired
    public MonitoreoController(MonitoreoService monitoreoService) {
        this.monitoreoService = monitoreoService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardAnaliticoResponse> obtenerDashboard(
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {

        DashboardAnaliticoResponse dto = monitoreoService.calcularDashboard(authorization);
        return ResponseEntity.ok(dto);
    }
}
