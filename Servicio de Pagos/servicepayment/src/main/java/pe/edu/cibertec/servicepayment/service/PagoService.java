package pe.edu.cibertec.servicepayment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.servicepayment.dto.PagoRequestDTO;
import pe.edu.cibertec.servicepayment.dto.PagoResponseDTO;
import pe.edu.cibertec.servicepayment.mapper.PagoMapper;
import pe.edu.cibertec.servicepayment.model.Pago;
import pe.edu.cibertec.servicepayment.producer.ObjectProducer;
import pe.edu.cibertec.servicepayment.repository.PagoRepository;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private ObjectProducer producer;

    public PagoResponseDTO save(PagoRequestDTO dto) {
        Pago pago = PagoMapper.toEntity(dto);
        pago.setEstadoPago("CONFIRMADO");
        Pago guardado = pagoRepository.save(pago);
        producer.sendUserEvent(guardado);
        return PagoMapper.toResponseDto(guardado);
    }
}
