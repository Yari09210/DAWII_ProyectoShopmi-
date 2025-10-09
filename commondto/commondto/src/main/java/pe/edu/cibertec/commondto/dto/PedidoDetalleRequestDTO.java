package pe.edu.cibertec.commondto.dto;

import java.time.LocalDate;
import java.util.List;

public class PedidoDetalleRequestDTO {

    private Long codUsuario;
    private LocalDate fecPed;
    private double precioTotal;
    private Long codEstado;
    private boolean estPed;
    private List<DetallePedidoRequestDTO> DetallePedido;

    public PedidoDetalleRequestDTO() {
    }

    public PedidoDetalleRequestDTO(Long codUsuario, LocalDate fecPed, double precioTotal, Long codEstado, boolean estPed, List<DetallePedidoRequestDTO> detallePedido) {
        this.codUsuario = codUsuario;
        this.fecPed = fecPed;
        this.precioTotal = precioTotal;
        this.codEstado = codEstado;
        this.estPed = estPed;
        DetallePedido = detallePedido;
    }

    public Long getCodUsuario() {
        return codUsuario;
    }

    public void setCodUsuario(Long codUsuario) {
        this.codUsuario = codUsuario;
    }

    public LocalDate getFecPed() {
        return fecPed;
    }

    public void setFecPed(LocalDate fecPed) {
        this.fecPed = fecPed;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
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

    public List<DetallePedidoRequestDTO> getDetallePedido() {
        return DetallePedido;
    }

    public void setDetallePedido(List<DetallePedidoRequestDTO> detallePedido) {
        DetallePedido = detallePedido;
    }
}
