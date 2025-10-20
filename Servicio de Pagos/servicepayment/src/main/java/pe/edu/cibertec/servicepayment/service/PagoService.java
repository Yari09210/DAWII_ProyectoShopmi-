package pe.edu.cibertec.servicepayment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.servicepayment.model.Pago;
import pe.edu.cibertec.servicepayment.producer.ObjectProducer;
import pe.edu.cibertec.servicepayment.repository.PagoRepository;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;
    @Autowired
    private ObjectProducer producer;

    public Pago save(Pago pago){
        Pago p = pagoRepository.save(pago);
        p.setEstadoPago("CONFIRMADO");
        Pago obj = pagoRepository.save(p);
        producer.sendUserEvent(obj);
        return obj;
    }
}
