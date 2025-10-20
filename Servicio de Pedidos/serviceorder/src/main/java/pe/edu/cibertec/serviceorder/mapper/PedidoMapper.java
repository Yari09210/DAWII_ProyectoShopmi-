package pe.edu.cibertec.serviceorder.mapper;

import pe.edu.cibertec.commondto.dto.PedidoDetalleRequestDTO;
import pe.edu.cibertec.commondto.dto.PedidoOneResponseDTO;
import pe.edu.cibertec.commondto.dto.PedidoResponseDTO;
import pe.edu.cibertec.serviceorder.model.Pedido;

public class PedidoMapper {

    public static PedidoResponseDTO entityToResponseDto(Pedido pedido){
        PedidoResponseDTO dto = new PedidoResponseDTO();
        dto.setCodPedido(pedido.getCodpedido());
        dto.setFecPed(pedido.getFecped());
        dto.setCliente(pedido.getNomusuario());
        dto.setPrecioTotal(pedido.getPreciototal());
        dto.setNomEstado(pedido.getNomEstado());
        dto.setCantidadTotal(pedido.getCantidad());
        return dto;
    }

    public static PedidoOneResponseDTO entityToOneResponseDto(Pedido pedido){
        PedidoOneResponseDTO dto = new PedidoOneResponseDTO();
        dto.setCodPedido(pedido.getCodpedido());
        dto.setCliente(pedido.getNomusuario());
        dto.setFecPed(pedido.getFecped());
        dto.setCodEstado(pedido.getCodEstado());
        dto.setPrecioTotal(pedido.getPreciototal());
        return dto;
    }

    public static Pedido requestDtoToEntity(PedidoDetalleRequestDTO pedidoDetalleRequestDTO, String cliente){
        Pedido obj = new Pedido();
        obj.setCodusuario(pedidoDetalleRequestDTO.getCodUsuario());
        obj.setNomusuario(cliente);
        obj.setFecped(pedidoDetalleRequestDTO.getFecPed());
        obj.setPreciototal(pedidoDetalleRequestDTO.getPrecioTotal());
        obj.setCodEstado(pedidoDetalleRequestDTO.getCodEstado());
        return obj;
    }
}
