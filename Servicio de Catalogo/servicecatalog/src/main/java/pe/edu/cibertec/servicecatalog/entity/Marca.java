package pe.edu.cibertec.servicecatalog.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "MARCA")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Marca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CODMARCA")
    private Long id;

    @Column(name = "IMGMARCA", nullable = false, length = 50)
    private String img;

    @Column(name = "NOMBREMARCA", nullable = false, length = 25)
    private String nombre;

    @Column(name = "ESTMARCA", nullable = false)
    private boolean estado;

    @Column(name = "FECHACREACION", insertable = false, updatable = false)
    private LocalDateTime creado;

    @Column(name = "FECHAACTUALIZA", insertable = false)
    private LocalDateTime actualizado;
}
