package pe.edu.cibertec.serviceorder.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "PEDIDO")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codpedido;

    @Column(name = "CODUSUARIO", nullable = false)
    private Long codusuario;

    @Column(name = "NOMUSUARIO", nullable = false, length = 200)
    private String nomusuario;

    @Column(name = "FECPED", nullable = false)
    private LocalDate fecped;

    @Column(name = "PRECIOTOTAL", nullable = false)
    private double preciototal;

    @Column(name = "CANTIDAD", nullable = false)
    private int cantidad;

    @Column(name = "CODESTADO", nullable = false)
    private Long codEstado;

    @Column(name = "NOMESTADO", nullable = false, length = 50)
    private String nomEstado;

    @Column(name = "FECHACREACION", updatable = false, insertable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "FECHAACTUALIZA", insertable = false)
    private LocalDateTime fechaActualiza;

}
