package pe.edu.cibertec.commondto.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PedidoOneResponseDTO {

    private Long codPedido;
    private String cliente;
    private LocalDate fecPed;
    private double PrecioTotal;
    private Long codEstado;
    private boolean estPed;

    public PedidoOneResponseDTO(Long codPedido, String cliente, LocalDate fecPed, double precioTotal, Long codEstado, boolean estPed) {
        this.codPedido = codPedido;
        this.cliente = cliente;
        this.fecPed = fecPed;
        PrecioTotal = precioTotal;
        this.codEstado = codEstado;
        this.estPed = estPed;
    }

    public PedidoOneResponseDTO() {
    }

    public Long getCodPedido() {
        return codPedido;
    }

    public void setCodPedido(Long codPedido) {
        this.codPedido = codPedido;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public LocalDate getFecPed() {
        return fecPed;
    }

    public void setFecPed(LocalDate fecPed) {
        this.fecPed = fecPed;
    }

    public double getPrecioTotal() {
        return PrecioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        PrecioTotal = precioTotal;
    }

    public Long getCodEstado() {
        return codEstado;
    }

    public void setCodEstado(Long codEstado) {
        this.codEstado = codEstado;
    }

    public boolean isEstPed() {
        return estPed;
    }

    public void setEstPed(boolean estPed) {
        this.estPed = estPed;
    }
}
