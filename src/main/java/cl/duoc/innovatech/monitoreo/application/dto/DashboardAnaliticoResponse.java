package cl.duoc.innovatech.monitoreo.application.dto;

import lombok.*;

/**
 * DTO de salida que agrupa indicadores calculados por el servicio de monitoreo/analítica.
 * Todos los nombres y comentarios están en español según la convención del proyecto.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardAnaliticoResponse {

    // Total de proyectos conocidos
    private Long totalProyectos;

    // Proyectos que están en estado ACTIVO
    private Long proyectosActivos;

    // Total de recursos asignados a proyectos
    private Long totalRecursosAsignados;

    // Porcentaje de eficiencia calculado (0-100)
    private Double eficienciaPorcentaje;

}
