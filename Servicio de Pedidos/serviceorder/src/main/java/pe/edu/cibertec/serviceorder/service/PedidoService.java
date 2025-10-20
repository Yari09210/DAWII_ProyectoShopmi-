package pe.edu.cibertec.serviceorder.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import pe.edu.cibertec.commondto.dto.PedidoResponseDTO;
import pe.edu.cibertec.commondto.dto.ProductoResponseDTO;
import pe.edu.cibertec.serviceorder.client.ProductoClient;
import pe.edu.cibertec.serviceorder.mapper.PedidoMapper;
import pe.edu.cibertec.serviceorder.model.DetallePedido;
import pe.edu.cibertec.serviceorder.model.DetallePedidoId;
import pe.edu.cibertec.serviceorder.model.EstadoPedido;
import pe.edu.cibertec.serviceorder.model.Pedido;
import pe.edu.cibertec.serviceorder.producer.ObjectProducer;
import pe.edu.cibertec.serviceorder.repository.DetallePedidoRepository;
import pe.edu.cibertec.serviceorder.repository.EstadoPedidoRepository;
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
    private EstadoPedidoRepository estadoPedidoRepository;
    @Autowired
    private ObjectProducer objectProducer;
    @Autowired
    private ProductoClient productoClient;

    public List<PedidoResponseDTO> listarPedidos(){
        return pedidoRepository.findAllByOrderByFecpedDesc().stream().map(PedidoMapper::entityToResponseDto).toList();
    }

    public List<Pedido> obtenerPedidosPorUsuario(Long codUsuario){
        return pedidoRepository.findByCodusuarioOrderByFecpedDesc(codUsuario);
    }

    public Optional<Pedido> obtenerPedido(Long codPedido){
        return pedidoRepository.findById(codPedido);
    }

    @Transactional
    public Pedido crearPedido(Pedido pedido, List<DetallePedido> detalles){

        for(DetallePedido detalle : detalles){
            Long codProducto = detalle.getId().getCodproducto();
            int cantidad = detalle.getCantidad();

            Boolean stockDisponible;
            try{
                stockDisponible = productoClient.verificarStockProducto(codProducto, cantidad);
            } catch (Exception e) {
                throw new RuntimeException("Error al verificar el stock del producto " + codProducto);
            }

            if (Boolean.FALSE.equals(stockDisponible)) {
                throw new IllegalArgumentException("Stock insuficiente para el producto " + codProducto);
            }
        }

        Pedido creado = pedidoRepository.save(pedido);
        for(DetallePedido detalle : detalles){
            ProductoResponseDTO producto = productoClient.obtenerProducto(detalle.getId().getCodproducto());
            if(producto != null){
                DetallePedidoId id = new DetallePedidoId();
                id.setCodpedido(creado.getCodpedido());
                id.setCodproducto(detalle.getId().getCodproducto());
                detalle.setId(id);
                detalle.setNomproducto(producto.getNomProducto());
                detalle.setImgproducto(producto.getImgProducto());
                detalle.setPreUni(producto.getPreUni());
                detallePedidoRepository.save(detalle);
            }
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
        return creado;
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
        EstadoPedido estadoPedido = estadoPedidoRepository.findByNomEstadoIgnoreCase("CANCELADO").orElse(null);
        if(estadoPedido == null){
            return false;
        }
        pedido.setCodEstado(estadoPedido.getCodEstado());
        pedido.setNomEstado(estadoPedido.getNomEstado());
        pedidoRepository.save(pedido);
        return true;
    }
}
