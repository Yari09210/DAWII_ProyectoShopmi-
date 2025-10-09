package pe.edu.cibertec.serviceorder.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import pe.edu.cibertec.serviceorder.model.DetallePedido;
import pe.edu.cibertec.serviceorder.model.DetallePedidoId;
import pe.edu.cibertec.serviceorder.model.Pedido;
import pe.edu.cibertec.serviceorder.producer.ObjectProducer;
import pe.edu.cibertec.serviceorder.repository.DetallePedidoRepository;
import pe.edu.cibertec.serviceorder.repository.PedidoRepository;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private DetallePedidoRepository detallePedidoRepository;
    @Autowired
    private ObjectProducer objectProducer;

    public List<Pedido> findAll(){
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> obtenerPedido(Long codPedido){
        return pedidoRepository.findById(codPedido);
    }

    @Transactional
    public Pedido crearPedido(Pedido pedido, List<DetallePedido> detalles){
        Pedido saved = pedidoRepository.save(pedido);

        for(DetallePedido detalle : detalles){
            DetallePedidoId id = new DetallePedidoId();
            id.setCodpedido(saved.getCodpedido());
            id.setCodproducto(detalle.getId().getCodproducto());
            detalle.setId(id);
            detallePedidoRepository.save(detalle);
        }

        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit(){
                Map<Long, Integer> productos = detalles.stream()
                        .collect(Collectors.toMap(
                                d -> d.getId().getCodproducto(),
                                DetallePedido::getCantidad,
                                Integer::sum
                        ));

                objectProducer.sendUserEvent(productos);
            }
        });

        return saved;
    }

    public Pedido actualizarPedido(Long codPedido, Long codEstado){
        Pedido pedido = pedidoRepository.findById(codPedido)
                .orElseThrow(() -> new EntityNotFoundException("Pedido no encontrado"));

        pedido.setCodEstado(codEstado);
        return pedidoRepository.save(pedido);
    }

    public boolean eliminarPedido(Long codPedido){
        Pedido pedido = pedidoRepository.findById(codPedido)
                .orElseThrow(() -> new EntityNotFoundException("Pedido no encontrado"));
        if(!pedido.isEstped()) return false;
        pedido.setEstped(false);
        return true;
    }
}
