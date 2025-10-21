package pe.edu.cibertec.serviceorder.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import pe.edu.cibertec.commondto.dto.*;
import pe.edu.cibertec.serviceorder.client.ProductoClient;
import pe.edu.cibertec.serviceorder.client.UsuarioClient;
import pe.edu.cibertec.serviceorder.mapper.PedidoMapper;
import pe.edu.cibertec.serviceorder.model.DetallePedido;
import pe.edu.cibertec.serviceorder.model.DetallePedidoId;
import pe.edu.cibertec.serviceorder.model.EstadoPedido;
import pe.edu.cibertec.serviceorder.model.Pedido;
import pe.edu.cibertec.serviceorder.producer.ObjectProducer;
import pe.edu.cibertec.serviceorder.repository.DetallePedidoRepository;
import pe.edu.cibertec.serviceorder.repository.EstadoPedidoRepository;
import pe.edu.cibertec.serviceorder.repository.PedidoRepository;
import java.time.LocalDate;
import java.util.List;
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
    @Autowired
    private UsuarioClient usuarioClient;

    public List<PedidoResponseDTO> listarPedidos(){
        return pedidoRepository.findAllByOrderByFecpedDesc().stream().map(PedidoMapper::toResponseDto).toList();
    }

    public List<Pedido> obtenerPedidosPorUsuario(Long codUsuario){
        return pedidoRepository.findByCodusuarioOrderByFecpedDesc(codUsuario);
    }

    public Optional<Pedido> obtenerPedido(Long codPedido){
        return pedidoRepository.findById(codPedido);
    }

    @Transactional
    public PedidoResponseDTO crearPedido(PedidoDetalleRequestDTO request){
        if (request.getFecPed() == null || request.getFecPed().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha del pedido no es válida.");
        }

        int cantidadTotal = 0;

        for (DetallePedidoRequestDTO detalle : request.getDetallePedido()) {
            Long codProducto = detalle.getCodProducto();
            int cantidad = detalle.getCantidad();

            boolean stockDisponible = productoClient.verificarStockProducto(codProducto, cantidad);
            if (!stockDisponible) {
                throw new IllegalArgumentException("Stock insuficiente para el producto " + codProducto);
            }

            cantidadTotal += cantidad;
        }

        var usuario = usuarioClient.findById(request.getCodUsuario());
        var estadoPedido = estadoPedidoRepository.findById(request.getCodEstado())
                .orElseThrow(() -> new IllegalArgumentException("Estado no encontrado"));
        var pedido = PedidoMapper.toEntity(
                request,
                usuario.getNombre() + " " + usuario.getApellido(),
                estadoPedido.getNomEstado(),
                cantidadTotal
        );
        var creado = pedidoRepository.save(pedido);

        for (DetallePedidoRequestDTO detalle : request.getDetallePedido()) {
            var producto = productoClient.obtenerProducto(detalle.getCodProducto());
            if (producto == null) continue;
            DetallePedido detallePedido = new DetallePedido();
            DetallePedidoId id = new DetallePedidoId(creado.getCodpedido(), producto.getCodProducto());

            detallePedido.setId(id);
            detallePedido.setNomproducto(producto.getNomProducto());
            detallePedido.setImgproducto(producto.getImgProducto());
            detallePedido.setPreUni(producto.getPreUni());
            detallePedido.setCantidad(detalle.getCantidad());

            detallePedidoRepository.save(detallePedido);
        }

        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                var productos = request.getDetallePedido().stream()
                        .collect(Collectors.toMap(
                                DetallePedidoRequestDTO::getCodProducto,
                                DetallePedidoRequestDTO::getCantidad,
                                Integer::sum
                        ));
                objectProducer.sendUserEvent(productos);
            }
        });
        return PedidoMapper.toResponseDto(creado);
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
