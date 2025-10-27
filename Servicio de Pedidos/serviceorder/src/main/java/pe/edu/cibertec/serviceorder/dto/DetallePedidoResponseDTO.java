package pe.edu.cibertec.serviceorder.dto;

import lombok.Data;

@Data
public class DetallePedidoResponseDTO {
    private Long codProducto;
    private String imgProducto;
    private String nomProducto;
    private double preUni;
    private int cantidad;
}
