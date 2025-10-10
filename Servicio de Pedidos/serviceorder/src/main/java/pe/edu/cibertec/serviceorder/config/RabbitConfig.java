package pe.edu.cibertec.serviceorder.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${app.queue.name:newQueue}")
    private String queueName;

    @Value("${app.queue.pagos:paymentQueue}")
    private String pagosQueue;

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public Queue firstQueue(){
        return new Queue(queueName, true);
    }

    @Bean
    public Queue secondQueue(){
        return new Queue(pagosQueue, true);
    }
}
