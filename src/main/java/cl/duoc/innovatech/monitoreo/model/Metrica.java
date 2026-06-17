package cl.duoc.innovatech.monitoreo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "metricas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Metrica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String tipoEvento; // INFO, ERROR, PERFORMANCE

    @Column(nullable = false, length = 50)
    private String componente; // BFF, GATEWAY, MS

    private String descripcion;
    private Long duracionMs;
    private Long usuarioId;
    private LocalDateTime fechaRegistro;
}