package pe.edu.cibertec.commondto.dto;

import lombok.Data;

@Data
public class DetallePedidoResponseDTO {
    private Long codProducto;
    private String imgProducto;
    private String nomProducto;
    private double preUni;
    private int cantidad;
}
