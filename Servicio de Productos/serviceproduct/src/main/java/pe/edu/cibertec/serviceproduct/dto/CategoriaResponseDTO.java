package pe.edu.cibertec.serviceproduct.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaResponseDTO {

    private long codcategoria;
    private String imgcategoria;
    private String nomcategoria;
    private boolean estcategoria;
}

