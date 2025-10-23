package pe.edu.cibertec.serviceorder.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.serviceorder.dto.PagoResponseDTO;
import pe.edu.cibertec.serviceorder.model.EstadoPedido;
import pe.edu.cibertec.serviceorder.service.EstadoPedidoService;
import pe.edu.cibertec.serviceorder.service.PedidoService;

@Service
public class ObjectConsumer {

    @Autowired
    private PedidoService pedidoService;
    @Autowired
    private EstadoPedidoService estadoPedidoService;

    @RabbitListener(queues = "${app.queue.name:paymentQueue}")
    public void receiveEvent(PagoResponseDTO dto) {
        if ("CONFIRMADO".equalsIgnoreCase(dto.getEstadoPago())) {
            EstadoPedido estado = estadoPedidoService.findByNomEstado("Pagado").orElse(null);
            if (estado != null) {
                pedidoService.actualizarPedido(dto.getCodPedido(), estado.getCodEstado());
                System.out.println("Pedido actualizado a 'Pagado' (pedido: " + dto.getCodPedido() + ")");
            } else {
                System.err.println("Estado 'Pagado' no encontrado");
            }
        }
    }
}
