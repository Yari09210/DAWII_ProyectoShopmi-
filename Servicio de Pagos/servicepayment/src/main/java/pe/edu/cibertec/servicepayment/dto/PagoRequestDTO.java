package pe.edu.cibertec.servicepayment.dto;

import lombok.Data;

@Data
public class PagoRequestDTO {
    private Long codPedido;
    private double precioTotal;
}
