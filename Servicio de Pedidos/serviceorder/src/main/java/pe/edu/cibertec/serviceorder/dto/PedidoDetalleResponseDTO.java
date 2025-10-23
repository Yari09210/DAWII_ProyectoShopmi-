package pe.edu.cibertec.serviceorder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import java.util.List;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class PedidoDetalleResponseDTO {
    private PedidoOneResponseDTO pedido;
    private List<DetallePedidoResponseDTO> detalles;
}
