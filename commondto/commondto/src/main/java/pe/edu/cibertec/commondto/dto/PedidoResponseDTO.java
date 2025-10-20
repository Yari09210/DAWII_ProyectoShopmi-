package pe.edu.cibertec.commondto.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PedidoResponseDTO {
    private Long codPedido;
    private LocalDate fecPed;
    private String cliente;
    private double precioTotal;
    private String nomEstado;
    private int cantidadTotal;
}
