package pe.edu.cibertec.serviceorder.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import pe.edu.cibertec.serviceorder.dto.PedidoDetalleRequestDTO;
import pe.edu.cibertec.serviceorder.dto.PedidoOneResponseDTO;
import pe.edu.cibertec.serviceorder.dto.PedidoResponseDTO;
import pe.edu.cibertec.serviceorder.model.Pedido;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PedidoMapper {

    public static PedidoResponseDTO toResponseDto(Pedido entity) {
        if (entity == null) return null;
        return PedidoResponseDTO.builder()
                .codPedido(entity.getCodpedido())
                .cliente(entity.getNomusuario())
                .fecPed(entity.getFecped())
                .precioTotal(entity.getPreciototal())
                .nomEstado(entity.getNomEstado())
                .cantidadTotal(entity.getCantidad())
                .build();
    }

    public static PedidoOneResponseDTO toOneResponseDto(Pedido entity) {
        if (entity == null) return null;

        return PedidoOneResponseDTO.builder()
                .codPedido(entity.getCodpedido())
                .cliente(entity.getNomusuario())
                .fecPed(entity.getFecped())
                .PrecioTotal(entity.getPreciototal())
                .codEstado(entity.getCodEstado())
                .build();
    }

    public static Pedido toEntity(PedidoDetalleRequestDTO dto, String nombreCompletoUsuario, Long codEstado, String nomEstado, int cantidadTotal) {
        if (dto == null) return null;
        return Pedido.builder()
                .codusuario(dto.getCodUsuario())
                .nomusuario(nombreCompletoUsuario)
                .fecped(dto.getFecPed())
                .preciototal(cantidadTotal)
                .codEstado(codEstado)
                .nomEstado(nomEstado)
                .cantidad(cantidadTotal)
                .build();
    }
}
