package pe.edu.cibertec.serviceorder.dto;

import lombok.Data;

@Data
public class DetallePedidoRequestDTO {
    private Long codProducto;
    private int cantidad;
}
