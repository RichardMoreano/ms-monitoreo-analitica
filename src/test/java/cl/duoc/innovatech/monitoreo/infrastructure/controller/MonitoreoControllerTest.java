package cl.duoc.innovatech.monitoreo.infrastructure.controller;

import cl.duoc.innovatech.monitoreo.application.dto.DashboardAnaliticoResponse;
import cl.duoc.innovatech.monitoreo.application.service.MonitoreoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class MonitoreoControllerTest {

    private MockMvc mockMvc;
    private MonitoreoService monitoreoService;

    @BeforeEach
    public void setup() {
        monitoreoService = mock(MonitoreoService.class);
        MonitoreoController controller = new MonitoreoController(monitoreoService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    public void obtenerDashboard_devuelveJsonValido() throws Exception {
    DashboardAnaliticoResponse mockResponse = new DashboardAnaliticoResponse(10L, 5L, 20L, 50.0);

    when(monitoreoService.calcularDashboard(null)).thenReturn(mockResponse);

    mockMvc.perform(get("/api/monitoreo/dashboard")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.totalProyectos").value(10))
        .andExpect(jsonPath("$.proyectosActivos").value(5));
    }
}
