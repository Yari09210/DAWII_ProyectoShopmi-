package pe.edu.cibertec.servicepayment.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "PAGO")
@Data
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CODPAGO")
    private Long codPago;

    @Column(name = "CODPEDIDO", nullable = false)
    private Long codPedido;

    @Column(name = "PRECIOTOTAL", nullable = false)
    private double precioTotal;

    @Column(name = "METODOPAGO", nullable = false, length = 50)
    private String metodoPago = "PAYPAL";

    @Column(name = "ESTADOPAGO", nullable = false, length = 20)
    private String estadoPago = "PENDIENTE";

    // @Column(name = "CODTRANSACCION", length = 100)
    // private String codTransaccion;

    @Column(name = "FECHACREACION", updatable = false, insertable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "FECHAACTUALIZA", insertable = false)
    private LocalDateTime fechaActualiza;
}
