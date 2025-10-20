package pe.edu.cibertec.commondto.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
public class PedidoOneResponseDTO {

    private Long codPedido;
    private String cliente;
    private LocalDate fecPed;
    private double PrecioTotal;
    private Long codEstado;
}
