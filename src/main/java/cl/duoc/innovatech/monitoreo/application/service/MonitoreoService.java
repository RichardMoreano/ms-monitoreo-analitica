package cl.duoc.innovatech.monitoreo.application.service;

import cl.duoc.innovatech.monitoreo.application.dto.DashboardAnaliticoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

/**
 * Servicio que orquesta llamadas a ms-gestion-proyectos y ms-gestion-recursos
 * para calcular indicadores analíticos en memoria.
 */
@Service
public class MonitoreoService {

    private final RestTemplate restTemplate;

    @Autowired
    public MonitoreoService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private final String SERVICIO_PROYECTO_URL = "http://localhost:8081/api/proyectos";
    private final String SERVICIO_RECURSO_URL = "http://localhost:8082/api/recursos";

    /**
     * Calcula los indicadores analíticos combinando datos de proyectos y recursos.
     * Se reenvía la cabecera Authorization/identidad tal cual fue recibida.
     */
    public DashboardAnaliticoResponse calcularDashboard(String authorizationHeader) {

        HttpHeaders headers = new HttpHeaders();
        if (authorizationHeader != null) {
            headers.set("Authorization", authorizationHeader);
        }

        HttpEntity<String> entity = new HttpEntity<>(headers);

    ParameterizedTypeReference<List<Map<String, Object>>> tipoListaMapa = new ParameterizedTypeReference<>() {};

    ResponseEntity<List<Map<String, Object>>> proyectosResp = restTemplate.exchange(
        SERVICIO_PROYECTO_URL,
        HttpMethod.GET,
        entity,
        tipoListaMapa
    );

    ResponseEntity<List<Map<String, Object>>> recursosResp = restTemplate.exchange(
        SERVICIO_RECURSO_URL,
        HttpMethod.GET,
        entity,
        tipoListaMapa
    );

    List<Map<String, Object>> proyectos = proyectosResp.getBody();
    List<Map<String, Object>> recursos = recursosResp.getBody();

        long totalProyectos = proyectos != null ? proyectos.size() : 0;
        long proyectosActivos = 0;
        long totalRecursosAsignados = recursos != null ? recursos.size() : 0;

        if (proyectos != null) {
            for (Map<String, Object> p : proyectos) {
                String estado = p.get("estado") != null ? p.get("estado").toString() : "";
                if ("ACTIVO".equalsIgnoreCase(estado)) {
                    proyectosActivos++;
                }
            }
        }

        // Eficiencia: cálculo seguro evitando división por cero y forzando operación en punto flotante
        double eficiencia = 0.0;
        if (totalProyectos > 0) {
            eficiencia = ((double) proyectosActivos / (double) totalProyectos) * 100.0;
        } else {
            eficiencia = 0.0; // por convención, si no hay proyectos la eficiencia es 0
        }

    return new DashboardAnaliticoResponse(
        totalProyectos,
        proyectosActivos,
        totalRecursosAsignados,
        eficiencia
    );
    }
}
