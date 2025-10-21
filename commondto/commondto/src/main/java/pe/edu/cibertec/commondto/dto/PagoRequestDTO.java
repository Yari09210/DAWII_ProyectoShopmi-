package pe.edu.cibertec.commondto.dto;

import lombok.Data;

@Data
public class PagoRequestDTO {
    private Long codPedido;
    private double precioTotal;
}
