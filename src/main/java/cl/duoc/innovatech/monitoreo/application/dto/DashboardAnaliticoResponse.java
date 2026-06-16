package cl.duoc.innovatech.monitoreo.application.dto;

/**
 * DTO que representa las métricas consolidadas del dashboard.
 */
public class DashboardAnaliticoResponse {
    private Long totalProyectos;
    private Long proyectosActivos;
    private Long totalRecursosAsignados;
    private Double eficienciaPorcentaje;

    public DashboardAnaliticoResponse() {}

    public DashboardAnaliticoResponse(long totalProyectos, long proyectosActivos, long totalRecursosAsignados, double eficienciaPorcentaje) {
        this.totalProyectos = totalProyectos;
        this.proyectosActivos = proyectosActivos;
        this.totalRecursosAsignados = totalRecursosAsignados;
        this.eficienciaPorcentaje = eficienciaPorcentaje;
    }

    public Long getTotalProyectos() { return totalProyectos; }
    public void setTotalProyectos(Long totalProyectos) { this.totalProyectos = totalProyectos; }

    public Long getProyectosActivos() { return proyectosActivos; }
    public void setProyectosActivos(Long proyectosActivos) { this.proyectosActivos = proyectosActivos; }

    public Long getTotalRecursosAsignados() { return totalRecursosAsignados; }
    public void setTotalRecursosAsignados(Long totalRecursosAsignados) { this.totalRecursosAsignados = totalRecursosAsignados; }

    public Double getEficienciaPorcentaje() { return eficienciaPorcentaje; }
    public void setEficienciaPorcentaje(Double eficienciaPorcentaje) { this.eficienciaPorcentaje = eficienciaPorcentaje; }
}
