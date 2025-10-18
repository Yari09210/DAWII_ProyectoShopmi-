package pe.edu.cibertec.serviceorder.controller;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<List<PedidoResponseDTO>> listarPedidos(){
        List<Pedido> listaPedidos = pedidoService.listarPedidos();
        List<UsuarioResponseDTO> listaUsuarios = usuarioClient.findAll().getBody();

        List<PedidoResponseDTO> response = listaPedidos.stream()
                                            .map(obj -> {
                                                UsuarioResponseDTO usuario = listaUsuarios.stream()
                                                        .filter(u -> u.getId().equals(obj.getCodusuario()))
                                                        .findFirst()
                                                        .orElse(null);

                                                String nombreCompleto = (usuario != null)
                                                        ? usuario.getNombre() + " " + usuario.getApellido()
                                                        : "Usuario desconocido";

                                                String nombreEstado = estadoPedidoService.findById(obj.getCodEstado())
                                                        .map(EstadoPedido::getNomEstado)
                                                        .orElse("Desconocido");

                                                int cantidadTotal = detallePedidoService.getCantidadTotalByPedido(obj.getCodpedido());

                                                return PedidoMapper.entityToResponseDto(obj, nombreCompleto, nombreEstado, cantidadTotal);
                                            }).toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/ObtenerPedidos/{codUsuario}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<List<PedidoResponseDTO>> obtenerPedidosPorUsuario(@PathVariable Long codUsuario){
        List<Pedido> listaPedidos = pedidoService.obtenerPedidosPorUsuario(codUsuario);
        UsuarioResponseDTO usuario = usuarioClient.findById(codUsuario).getBody();
        String nombreCompleto = (usuario != null)
                                ? usuario.getNombre() + " " + usuario.getApellido()
                                : "Usuario desconocido";

        List<PedidoResponseDTO> response = listaPedidos.stream()
                .map(obj -> {
                    String nombreEstado = estadoPedidoService.findById(obj.getCodEstado())
                            .map(EstadoPedido::getNomEstado)
                            .orElse("Desconocido");

                    int cantidadTotal = detallePedidoService.getCantidadTotalByPedido(obj.getCodpedido());

                    return PedidoMapper.entityToResponseDto(obj, nombreCompleto, nombreEstado, cantidadTotal);
                }).toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ObtenerPedido/{codPedido}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<PedidoDetalleResponseDTO> obtenerPedido(@PathVariable Long codPedido){
        PedidoOneResponseDTO pedido = pedidoService.obtenerPedido(codPedido)
                                                            .map(obj -> {
                                                                UsuarioResponseDTO usuario = usuarioClient.findById(obj.getCodusuario()).getBody();
                                                                String nombreCompleto = (usuario != null)
                                                                                        ? usuario.getNombre() + " " + usuario.getApellido()
                                                                                        : "Usuario desconocido";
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
    @PreAuthorize("hasAnyRole('CLIENTE')")
    public ResponseEntity<?> registrarPedido(@RequestBody PedidoDetalleRequestDTO pedidoDetallePedido){
        //Validación de fecha
        if (pedidoDetallePedido.getFecPed().isBefore(LocalDate.now())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "La fecha del pedido no es válida."));
        }

        //Mapeo de entidades
        Pedido pedidoCrear = PedidoMapper.requestDtoToEntity(pedidoDetallePedido);
        List<DetallePedido> detallesPedidoCrear = DetallePedidoMapper.requestDtoToEntity(pedidoDetallePedido.getDetallePedido());

        try {
            Pedido creado = pedidoService.crearPedido(pedidoCrear, detallesPedidoCrear);
            return ResponseEntity.ok(Map.of("mensaje", "¡Éxito! Pedido " + creado.getCodpedido() + " registrado"));
        //Errores controlados
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", e.getMessage()));
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of("mensaje", e.getMessage()));
        }
    }

    @PutMapping("/ActualizarPedido/{codPedido}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<?> actualizarPedido(@PathVariable Long codPedido, @RequestBody Long codEstado){
        try {
            Pedido actualizado = pedidoService.actualizarPedido(codPedido, codEstado);
            return ResponseEntity.ok(Map.of("mensaje", "Éxito! Pedido " + actualizado.getCodpedido() + " actualizado"));
        } catch(EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/EliminarPedido/{codPedido}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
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
