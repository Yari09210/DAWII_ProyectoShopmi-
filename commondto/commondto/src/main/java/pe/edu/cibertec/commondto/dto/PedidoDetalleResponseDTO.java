package pe.edu.cibertec.commondto.dto;

import java.util.List;

public class PedidoDetalleResponseDTO {
    private PedidoOneResponseDTO pedido;
    private List<ProductoPedidoResponseDTO> productos;

    public PedidoDetalleResponseDTO(PedidoOneResponseDTO pedido, List<ProductoPedidoResponseDTO> productos) {
        this.pedido = pedido;
        this.productos = productos;
    }

    public PedidoDetalleResponseDTO() {
    }

    public PedidoOneResponseDTO getPedido() {
        return pedido;
    }

    public void setPedido(PedidoOneResponseDTO pedido) {
        this.pedido = pedido;
    }

    public List<ProductoPedidoResponseDTO> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoPedidoResponseDTO> productos) {
        this.productos = productos;
    }
}
