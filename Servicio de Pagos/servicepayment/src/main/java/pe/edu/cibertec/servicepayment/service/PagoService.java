package pe.edu.cibertec.servicepayment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.servicepayment.model.Pago;
import pe.edu.cibertec.servicepayment.repository.PagoRepository;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    public Pago crearPago(Pago pago){
        Pago pagoCreado = pagoRepository.save(pago);
        //Comunicación con Paypal

        //Actualizar pago
        pagoCreado.setEstadoPago("CONFIRMADO");
        pagoRepository.save(pagoCreado);

        //Enviar mensaje por RabbitMQ para actualizar Pedido

        return pagoCreado;
    }
}
