package pe.edu.cibertec.serviceorder.controller;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.commondto.dto.*;
import pe.edu.cibertec.serviceorder.client.ProductoClient;
import pe.edu.cibertec.serviceorder.client.UsuarioClient;
import pe.edu.cibertec.serviceorder.mapper.DetallePedidoMapper;
import pe.edu.cibertec.serviceorder.mapper.PedidoMapper;
import pe.edu.cibertec.serviceorder.model.DetallePedido;
import pe.edu.cibertec.serviceorder.model.EstadoPedido;
import pe.edu.cibertec.serviceorder.model.Pedido;
import pe.edu.cibertec.serviceorder.service.DetallePedidoService;
import pe.edu.cibertec.serviceorder.service.EstadoPedidoService;
import pe.edu.cibertec.serviceorder.service.PedidoService;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;
    @Autowired
    private EstadoPedidoService estadoPedidoService;
    @Autowired
    private DetallePedidoService detallePedidoService;
    @Autowired
    private UsuarioClient usuarioClient;
    @Autowired
    private ProductoClient productoClient;

    @GetMapping("/ListarPedidos")
    public ResponseEntity<List<PedidoResponseDTO>> listarPedidos(){
        List<Pedido> listaPedidos = pedidoService.findAll();
        List<PedidoResponseDTO> response = listaPedidos.stream()
                                            .map(obj -> {
                                                UsuarioResponseDTO usuario = usuarioClient.findById(obj.getCodusuario()).getBody();
                                                String nombreCompleto = usuario.getNombre() + " " + usuario.getApellido();
                                                String nombreEstado = estadoPedidoService.findById(obj.getCodEstado())
                                                        .map(EstadoPedido::getNomEstado)
                                                        .orElse("Desconocido");
                                                int cantidadTotal = detallePedidoService.getCantidadTotalByPedido(obj.getCodpedido());
                                                return PedidoMapper.entityToResponseDto(obj, nombreCompleto, nombreEstado, cantidadTotal);
                                            }).toList();

        return ResponseEntity.ok(response);
    }

    //Traer proyecto de Yari
    @GetMapping("/ObtenerPedido/{codPedido}")
    public ResponseEntity<PedidoDetalleResponseDTO> obtenerPedido(@PathVariable Long codPedido){
        PedidoOneResponseDTO pedido = pedidoService.obtenerPedido(codPedido)
                                                            .map(obj -> {
                                                                UsuarioResponseDTO usuario = usuarioClient.findById(obj.getCodusuario()).getBody();
                                                                String nombreCompleto = usuario.getNombre() + " " + usuario.getApellido();
                                                                return PedidoMapper.entityToOneResponseDto(obj, nombreCompleto);
                                                            })
                                                            .orElseThrow();

        List<DetallePedido> detalles = detallePedidoService.obtenerDetallesPorPedido(codPedido);

        List<Long> codProductos = detalles.stream()
                                          .map(detallePedido -> detallePedido.getId().getCodproducto())
                                          .toList();

        List<ProductoResponseDTO> productos = productoClient.obtenerProductosPorId(codProductos).getBody();

        List<ProductoPedidoResponseDTO> productosFinal = detalles.stream()
                .map(detallePedido -> {
                        ProductoResponseDTO prod = productos.stream()
                                                            .filter(p -> p.getCodProducto().equals(detallePedido.getId().getCodproducto()))
                                                            .findFirst()
                                                            .orElseThrow();
                        return new ProductoPedidoResponseDTO(
                                prod.getImgProducto(),
                                prod.getNomProducto(),
                                detallePedido.getPreUni(),
                                detallePedido.getCantidad()
                        );
                   }).toList();

        PedidoDetalleResponseDTO response = new PedidoDetalleResponseDTO(pedido, productosFinal);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/RegistrarPedido")
    public ResponseEntity<?> registrarPedido(@RequestBody PedidoDetalleRequestDTO pedidoDetallePedido){
        if (pedidoDetallePedido.getFecPed().isBefore(LocalDate.now())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "La fecha del pedido no es válida."));
        }
        Pedido creado = pedidoService.crearPedido(PedidoMapper.requestDtoToEntity(pedidoDetallePedido), DetallePedidoMapper.requestDtoToEntity(pedidoDetallePedido.getDetallePedido()));
        return ResponseEntity.ok(Map.of("mensaje", "¡Éxito! Pedido " + creado.getCodpedido() + " registrado"));
    }

    @PutMapping("/ActualizarPedido/{codPedido}")
    public ResponseEntity<?> actualizarPedido(@PathVariable Long codPedido, @RequestBody Long codEstado){
        try {
            Pedido actualizado = pedidoService.actualizarPedido(codPedido, codEstado);
            return ResponseEntity.ok(Map.of("mensaje", "Éxito! Pedido " + actualizado.getCodpedido() + " actualizado"));
        } catch(EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/EliminarPedido/{codPedido}")
    public ResponseEntity<?> eliminarPedido(@PathVariable Long codPedido){
        try {
            boolean eliminado = pedidoService.eliminarPedido(codPedido);
            if(eliminado){
                return ResponseEntity.ok(Map.of("mensaje", "Éxito! Pedido desactivado"));
            } else {
                return ResponseEntity.badRequest().body(Map.of("mensaje", "¡Error! Pedido ya está desactivado"));
            }
        } catch(EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
