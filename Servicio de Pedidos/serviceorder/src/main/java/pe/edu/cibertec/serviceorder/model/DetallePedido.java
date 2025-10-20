package pe.edu.cibertec.serviceorder.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table( name = "DETALLEPEDIDO")
@Data
public class DetallePedido {
    @EmbeddedId
    private DetallePedidoId id;

    @Column(name = "IMGPRODUCTO", nullable = false, length = 50)
    private String imgproducto;

    @Column(name = "NOMPRODUCTO", nullable = false, length = 70)
    private String nomproducto;

    @Column(name = "PREUNI", nullable = false)
    private double preUni;

    @Column(name = "CANTIDAD", nullable = false)
    private int cantidad;

    @Column(name = "FECHACREACION")
    private LocalDateTime fechaCreacion;

    @Column(name = "FECHAACTUALIZA")
    private LocalDateTime fechaActualiza;
}
