package pe.edu.cibertec.serviceorder.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class PedidoResponseDTO {
    private Long codPedido;
    private LocalDate fecPed;
    private String cliente;
    private double precioTotal;
    private String nomEstado;
    private int cantidadTotal;
}
