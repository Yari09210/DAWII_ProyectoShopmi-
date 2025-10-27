package pe.edu.cibertec.servicepayment.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.servicepayment.dto.PagoResponseDTO;
import pe.edu.cibertec.servicepayment.mapper.PagoMapper;
import pe.edu.cibertec.servicepayment.model.Pago;

@Service
public class ObjectProducer {
    private final RabbitTemplate rabbitTemplate;

    @Value("${app.queue.name:paymentQueue}")
    private String queueName;

    public ObjectProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendUserEvent(Pago pago) {
        PagoResponseDTO dto = PagoMapper.toResponseDto(pago);
        rabbitTemplate.convertAndSend(queueName, dto);
        System.out.println("Mensaje enviado a RabbitMQ: " + dto);
    }
}
