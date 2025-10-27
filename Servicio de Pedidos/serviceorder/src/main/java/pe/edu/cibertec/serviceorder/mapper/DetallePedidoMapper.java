package pe.edu.cibertec.serviceorder.mapper;

import pe.edu.cibertec.serviceorder.dto.DetallePedidoRequestDTO;
import pe.edu.cibertec.serviceorder.dto.DetallePedidoResponseDTO;
import pe.edu.cibertec.serviceorder.model.DetallePedido;
import pe.edu.cibertec.serviceorder.model.DetallePedidoId;
import java.util.List;

public class DetallePedidoMapper {

    public static List<DetallePedido> requestDtoToEntity(List<DetallePedidoRequestDTO> detalles){
        return detalles.stream().map(dto -> {
            DetallePedidoId id = new DetallePedidoId();
            //id.setCodpedido(codPedido); //Se agregara en el create()
            id.setCodproducto(dto.getCodProducto());

            DetallePedido detalle = new DetallePedido();
            detalle.setId(id);
            //detallePedido.setCodPedido(); // Se agregara en el create()
            detalle.setCantidad(dto.getCantidad());
            detalle.setPreUni(detalle.getPreUni());
            return detalle;
        }).toList();
    }

    public static List<DetallePedidoResponseDTO> entityToResponseDto(List<DetallePedido> detalles){
        return detalles.stream().map(obj -> {
            DetallePedidoResponseDTO dto = new DetallePedidoResponseDTO();
            dto.setCodProducto(obj.getId().getCodproducto());
            dto.setImgProducto(obj.getImgproducto());
            dto.setNomProducto(obj.getNomproducto());
            dto.setPreUni(obj.getPreUni());
            dto.setCantidad(obj.getCantidad());
            return dto;
        }).toList();
    }
}
