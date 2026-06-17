package cl.duoc.innovatech.monitoreo.repository;

import cl.duoc.innovatech.monitoreo.model.Metrica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MetricaRepository extends JpaRepository<Metrica, Long> {
    
    long countByTipoEvento(String tipoEvento);
    
    @Query("SELECT COALESCE(AVG(m.duracionMs), 0) FROM Metrica m WHERE m.tipoEvento = 'PERFORMANCE'")
    double obtenerPromedioDuracionPerformance();
}