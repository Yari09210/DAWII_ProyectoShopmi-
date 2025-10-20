package pe.edu.cibertec.servicepayment.mapper;

import pe.edu.cibertec.commondto.dto.PagoRequestDTO;
import pe.edu.cibertec.commondto.dto.PagoResponseDTO;
import pe.edu.cibertec.servicepayment.model.Pago;

public class PagoMapper {

    public static Pago requestDTOToEntity(PagoRequestDTO dto){
        Pago pago = new Pago();
        pago.setCodPedido(dto.getCodPedido());
        pago.setMetodoPago(dto.getMetodoPago());
        pago.setPrecioTotal(dto.getPrecioTotal());
        return pago;
    }

    public static PagoResponseDTO entityToResponse(Pago pago){
        PagoResponseDTO response = new PagoResponseDTO();
        response.setCodPago(pago.getCodPago());
        response.setCodPedido(pago.getCodPedido());
        response.setEstadoPago(pago.getEstadoPago());
        return response;
    }
}
