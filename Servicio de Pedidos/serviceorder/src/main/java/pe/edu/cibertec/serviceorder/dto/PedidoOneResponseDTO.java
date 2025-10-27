package pe.edu.cibertec.serviceorder.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class PedidoOneResponseDTO {

    private Long codPedido;
    private String cliente;
    private LocalDate fecPed;
    private double PrecioTotal;
    private Long codEstado;
}
