package pe.edu.cibertec.serviceproduct.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.serviceproduct.service.ProductoService;

import java.util.Map;

@Service
public class ObjectConsumer {

    @Autowired
    private ProductoService productoService;

    @RabbitListener(queues = "${app.queue.name:newQueue}")
    public void receiveEvent(Map<Long, Integer> productosCantidades){
        productosCantidades.forEach((codProducto, cantidad) -> {
            //Actualizar stock de producto
            System.out.println("Producto: " + codProducto + " - Cantidad: " + cantidad);
            productoService.actualizarStockProducto(codProducto, cantidad);
        });
    }
}
