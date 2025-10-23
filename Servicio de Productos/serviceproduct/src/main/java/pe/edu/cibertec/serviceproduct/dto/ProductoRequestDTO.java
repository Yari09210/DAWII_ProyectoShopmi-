package pe.edu.cibertec.serviceproduct.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoRequestDTO {

    private Long codProducto;
    private String nomProducto;
    private String descripcion;
    private Double preUni;
    private Integer stock;
    private Boolean estProducto;
    private Long codCategoria;
    private Long codMarca;
}
