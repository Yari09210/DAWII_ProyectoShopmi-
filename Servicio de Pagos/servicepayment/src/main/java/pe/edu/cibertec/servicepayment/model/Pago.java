package pe.edu.cibertec.servicepayment.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "PAGO")
@Data
@Builder
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CODPAGO")
    private Long codPago;

    @Column(name = "CODPEDIDO", nullable = false)
    private Long codPedido;

    @Column(name = "PRECIOTOTAL", nullable = false)
    private double precioTotal;

    @Column(name = "ESTADOPAGO", nullable = false, length = 20)
    private String estadoPago = "PENDIENTE";

    @Column(name = "FECHACREACION", updatable = false, insertable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "FECHAACTUALIZA", insertable = false)
    private LocalDateTime fechaActualiza;
}
