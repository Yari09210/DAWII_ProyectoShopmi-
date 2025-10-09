package pe.edu.cibertec.commondto.dto;

public class DetallePedidoRequestDTO {

    private Long codProducto;
    private double preUni;
    private int cantidad;

    public DetallePedidoRequestDTO(Long codProducto, double preUni, int cantidad) {
        this.codProducto = codProducto;
        this.preUni = preUni;
        this.cantidad = cantidad;
    }

    public DetallePedidoRequestDTO() {
    }

    public Long getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(Long codProducto) {
        this.codProducto = codProducto;
    }

    public double getPreUni() {
        return preUni;
    }

    public void setPreUni(double preUni) {
        this.preUni = preUni;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
