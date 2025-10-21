package pe.edu.cibertec.commondto.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagoResponseDTO {
    private Long codPago;
    private Long codPedido;
    private String estadoPago;
    private String mensaje;
}
