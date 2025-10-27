package pe.edu.cibertec.servicecatalog.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "CATEGORIA")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CODCATEGORIA")
    private Long id;

    @Column(name = "IMGCATEGORIA", nullable = false, length = 50)
    private String img;

    @Column(name = "NOMCATEGORIA", nullable = false, length = 50)
    private String nombre;

    @Column(name = "ESTCATEGORIA", nullable = false)
    private boolean estado;

    @Column(name = "FECHACREACION", insertable = false, updatable = false)
    private LocalDateTime creado;

    @Column(name = "FECHAACTUALIZA", insertable = false)
    private LocalDateTime actualizado;

}
