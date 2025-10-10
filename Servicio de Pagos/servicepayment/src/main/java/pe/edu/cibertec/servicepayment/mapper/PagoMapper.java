package pe.edu.cibertec.servicepayment.mapper;

import pe.edu.cibertec.commondto.dto.PagoRequestDTO;
import pe.edu.cibertec.servicepayment.model.Pago;

public class PagoMapper {

    public static Pago requestDTOToEntity(PagoRequestDTO dto){
        Pago pago = new Pago();
        pago.setCodPedido(dto.getCodPedido());
        pago.setMetodoPago(dto.getMetodoPago());
        pago.setPrecioTotal(dto.getPrecioTotal());
        return pago;
    }
}
