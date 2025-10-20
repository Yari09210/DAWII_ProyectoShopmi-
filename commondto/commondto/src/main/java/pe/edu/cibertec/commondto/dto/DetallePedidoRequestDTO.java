package pe.edu.cibertec.commondto.dto;

import lombok.Data;

@Data
public class DetallePedidoRequestDTO {
    private Long codProducto;
    private int cantidad;
}
