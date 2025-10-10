package pe.edu.cibertec.serviceorder.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.serviceorder.service.PedidoService;

@Service
public class ObjectConsumer {
    @Autowired
    private PedidoService pedidoService;

    @RabbitListener(queues = "${app.queue.name:paymentQueue}")
    public void receiveEvent(String estadoPedido){

    }
}
