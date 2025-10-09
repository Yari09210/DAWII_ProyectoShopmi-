package pe.edu.cibertec.serviceorder.mapper;

import pe.edu.cibertec.commondto.dto.PedidoDetalleRequestDTO;
import pe.edu.cibertec.commondto.dto.PedidoOneResponseDTO;
import pe.edu.cibertec.commondto.dto.PedidoResponseDTO;
import pe.edu.cibertec.serviceorder.model.Pedido;

public class PedidoMapper {

    public static PedidoResponseDTO entityToResponseDto(Pedido pedido, String cliente, String nomEstado, int cantidadTotal){
        PedidoResponseDTO dto = new PedidoResponseDTO();
        dto.setCodPedido(pedido.getCodpedido());
        dto.setFecPed(pedido.getFecped());
        dto.setCliente(cliente);
        dto.setPrecioTotal(pedido.getPreciototal());
        dto.setCodEstado(pedido.getCodEstado());
        dto.setNomEstado(nomEstado);
        dto.setCantidadTotal(cantidadTotal);
        dto.setEstPed(pedido.isEstped());
        return dto;
    }

    public static PedidoOneResponseDTO entityToOneResponseDto(Pedido pedido, String cliente){
        PedidoOneResponseDTO dto = new PedidoOneResponseDTO();
        dto.setCodPedido(pedido.getCodpedido());
        dto.setFecPed(pedido.getFecped());
        dto.setCliente(cliente);
        dto.setCodEstado(pedido.getCodEstado());
        dto.setPrecioTotal(pedido.getPreciototal());
        return dto;
    }

    public static Pedido requestDtoToEntity(PedidoDetalleRequestDTO pedidoDetalleRequestDTO){
        Pedido obj = new Pedido();
        obj.setCodusuario(pedidoDetalleRequestDTO.getCodUsuario());
        obj.setFecped(pedidoDetalleRequestDTO.getFecPed());
        obj.setPreciototal(pedidoDetalleRequestDTO.getPrecioTotal());
        obj.setCodEstado(pedidoDetalleRequestDTO.getCodEstado());
        obj.setEstped(pedidoDetalleRequestDTO.isEstPed());
        return obj;
    }
}
