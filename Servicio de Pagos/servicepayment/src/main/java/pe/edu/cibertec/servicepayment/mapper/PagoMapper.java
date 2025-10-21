package pe.edu.cibertec.servicepayment.mapper;

import pe.edu.cibertec.commondto.dto.PagoRequestDTO;
import pe.edu.cibertec.commondto.dto.PagoResponseDTO;
import pe.edu.cibertec.servicepayment.model.Pago;

public final class PagoMapper {

    private PagoMapper() {
        throw new UnsupportedOperationException("Clase utilitaria");
    }

    public static Pago toEntity(PagoRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return Pago.builder()
                .codPedido(dto.getCodPedido())
                .metodoPago(dto.getMetodoPago())
                .precioTotal(dto.getPrecioTotal())
                .build();
    }

    public static PagoResponseDTO toResponseDto(Pago entity) {
        if (entity == null) {
            return null;
        }
        return PagoResponseDTO.builder()
                .codPago(entity.getCodPago())
                .codPedido(entity.getCodPedido())
                .estadoPago(entity.getEstadoPago())
                .build();
    }
}
