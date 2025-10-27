package pe.edu.cibertec.serviceproduct.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GenerationTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "PRODUCTO")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CODPRODUCTO")
    private long codproducto;

    @Column(name = "CODCATEGORIA", nullable = false)
    private long codcategoria;

    @Column(name = "IMGPRODUCTO", length = 50, nullable = false)
    private String imgproducto;

    @Column(name = "NOMPRODUCTO", length = 70, nullable = false)
    private String nomproducto;

    @Column(name = "DESCRIPCION", length = 300, nullable = false)
    private String descripcion;

    @Column(name = "PREUNI", nullable = false)
    private double preuni;

    @Column(name = "CODMARCA", nullable = false)
    private long codmarca;

    @Column(name = "STOCK",nullable = false)
    private int stock;

    @Column(name = "ESTPRODUCTO", nullable = false)
    private boolean estproducto;

    @Generated(value = GenerationTime.ALWAYS)
    @Column(name = "FECHACREACION", insertable = false, updatable = false)
    private LocalDateTime fechacreacion;

    @Generated(value = GenerationTime.ALWAYS)
    @Column(name = "FECHAACTUALIZA", insertable = false, updatable = false)
    private LocalDateTime fechaactualiza;
}

