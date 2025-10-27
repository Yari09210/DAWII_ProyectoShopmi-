package pe.edu.cibertec.serviceproduct.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoResponseDTO {

    private Long codProducto;
    private String imgProducto;
    private String nomProducto;
    private String descripcion;
    private double preUni;
    private int stock;
    private boolean estProducto;
    private String nomCategoria;
    private String nombreMarca;
}
