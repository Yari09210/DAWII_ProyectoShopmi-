package pe.edu.cibertec.commondto.dto;

public class PagoRequestDTO {

    private Long codPedido;
    private double precioTotal;
    private String metodoPago;


    public PagoRequestDTO(Long codPedido, double precioTotal, String metodoPago) {
        this.codPedido = codPedido;
        this.precioTotal = precioTotal;
        this.metodoPago = metodoPago;
    }

    public PagoRequestDTO() {
    }

    public Long getCodPedido() {
        return codPedido;
    }

    public void setCodPedido(Long codPedido) {
        this.codPedido = codPedido;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
}
