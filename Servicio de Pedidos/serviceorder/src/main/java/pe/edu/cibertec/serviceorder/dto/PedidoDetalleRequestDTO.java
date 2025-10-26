package pe.edu.cibertec.serviceorder.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Data
@RequiredArgsConstructor
public class PedidoDetalleRequestDTO {
    private Long codUsuario;
    private LocalDate fecPed;
    private List<DetallePedidoRequestDTO> DetallePedido;
}
