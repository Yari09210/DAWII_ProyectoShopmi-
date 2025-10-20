package pe.edu.cibertec.servicepayment.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.commondto.dto.PagoResponseDTO;
import pe.edu.cibertec.servicepayment.mapper.PagoMapper;
import pe.edu.cibertec.servicepayment.model.Pago;

import java.util.Map;

@Service
public class ObjectProducer {
    private final RabbitTemplate rabbitTemplate;

    public ObjectProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Value("${app.queue.name:paymentQueue}")
    private String queueName;

    public void sendUserEvent(Pago pago){
        PagoResponseDTO dto = PagoMapper.entityToResponse(pago);
        rabbitTemplate.convertAndSend(queueName, pago);
        System.out.println("Mensaje enviado");
    }
}
