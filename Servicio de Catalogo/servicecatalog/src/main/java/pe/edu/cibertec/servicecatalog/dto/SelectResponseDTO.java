package pe.edu.cibertec.servicecatalog.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SelectResponseDTO {

    private Long value;
    private String name;
}
