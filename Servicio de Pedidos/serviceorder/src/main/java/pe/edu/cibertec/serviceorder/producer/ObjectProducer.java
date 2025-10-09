package pe.edu.cibertec.serviceorder.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class ObjectProducer {

    private final RabbitTemplate rabbitTemplate;

    public ObjectProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Value("${app.queue.name:newQueue}")
    private String queueName;

    public void sendUserEvent(Map<Long, Integer> productosCantidades){
        rabbitTemplate.convertAndSend(queueName, productosCantidades);
        System.out.println("Mensaje enviado");
    }
}
