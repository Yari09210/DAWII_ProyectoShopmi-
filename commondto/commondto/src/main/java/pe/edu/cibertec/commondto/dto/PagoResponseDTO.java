package pe.edu.cibertec.commondto.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class PagoResponseDTO {
    private Long codPago;
    private Long codPedido;
    private String estadoPago;
}
