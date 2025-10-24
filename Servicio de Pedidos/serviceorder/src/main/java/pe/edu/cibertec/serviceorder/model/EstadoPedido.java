package pe.edu.cibertec.serviceorder.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "ESTADO_PEDIDO")
@Data
@Builder
public class EstadoPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CODESTADO")
    private Long codEstado;
    @Column(name = "NOMESTADO", nullable = false, length = 50)
    private String nomEstado;
    @Column(name = "FECHACREACION")
    private LocalDateTime fechaCreacion;
    @Column(name = "FECHAACTUALIZA")
    private LocalDateTime fechaActualiza;
}
