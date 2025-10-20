package pe.edu.cibertec.serviceorder.controller;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.commondto.dto.*;
import pe.edu.cibertec.serviceorder.client.ProductoClient;
import pe.edu.cibertec.serviceorder.mapper.DetallePedidoMapper;
import pe.edu.cibertec.serviceorder.mapper.PedidoMapper;
import pe.edu.cibertec.serviceorder.model.DetallePedido;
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
    private ProductoClient productoClient;

    @GetMapping("/ListarPedidos")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<List<PedidoResponseDTO>> listarPedidos(){
        List<PedidoResponseDTO> listadoPedidos = pedidoService.listarPedidos();
        return ResponseEntity.ok(listadoPedidos);
    }

    @GetMapping("/ObtenerPedido/{codPedido}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<PedidoDetalleResponseDTO> obtenerPedido(@PathVariable Long codPedido){
        PedidoOneResponseDTO pedido = pedidoService.obtenerPedido(codPedido)
                                                            .map(PedidoMapper::entityToOneResponseDto)
                                                            .orElseThrow();
        List<DetallePedidoResponseDTO> detalles = detallePedidoService.obtenerDetallesPorPedido(codPedido);
        PedidoDetalleResponseDTO response = new PedidoDetalleResponseDTO(pedido, detalles);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ObtenerPedidos/{codUsuario}")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<List<PedidoResponseDTO>> obtenerPedidosPorUsuario(@PathVariable Long codUsuario){
        List<Pedido> listaPedidos = pedidoService.obtenerPedidosPorUsuario(codUsuario);
        List<PedidoResponseDTO> response = listaPedidos.stream()
                .map(PedidoMapper::entityToResponseDto).toList();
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
            pedidoService.eliminarPedido(codPedido);
            return ResponseEntity.ok(Map.of("mensaje", "Su pedido se ha eliminado"));
        } catch(EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
