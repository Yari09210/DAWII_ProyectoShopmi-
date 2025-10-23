package pe.edu.cibertec.serviceorder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.serviceorder.client.ProductoClient;
import pe.edu.cibertec.serviceorder.dto.*;
import pe.edu.cibertec.serviceorder.mapper.PedidoMapper;
import pe.edu.cibertec.serviceorder.model.Pedido;
import pe.edu.cibertec.serviceorder.service.DetallePedidoService;
import pe.edu.cibertec.serviceorder.service.EstadoPedidoService;
import pe.edu.cibertec.serviceorder.service.PedidoService;
import java.util.List;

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
    public ResponseEntity<PedidoDetalleResponseDTO> obtenerPedido(@PathVariable Long codPedido){
        PedidoOneResponseDTO pedido = pedidoService.obtenerPedido(codPedido)
                                                            .map(PedidoMapper::toOneResponseDto)
                                                            .orElseThrow();
        List<DetallePedidoResponseDTO> detalles = detallePedidoService.obtenerDetallesPorPedido(codPedido);
        PedidoDetalleResponseDTO response = new PedidoDetalleResponseDTO(pedido, detalles);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ObtenerPedidos/{codUsuario}")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<List<PedidoResponseDTO>> obtenerPedidosPorUsuario(@PathVariable Long codUsuario){
        List<Pedido> listaPedidos = pedidoService.obtenerPedidosPorUsuario(codUsuario);
        List<PedidoResponseDTO> response = listaPedidos.stream().map(PedidoMapper::toResponseDto).toList();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/RegistrarPedido")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<ApiResultado> registrarPedido(@RequestBody PedidoDetalleRequestDTO dto){

        var pedidoCreado = pedidoService.crearPedido(dto);
        ApiResultado response = ApiResultado.builder()
                .status(HttpStatus.CREATED.value())
                .message("Pedido " + pedidoCreado.getCodPedido() + " registrado")
                .data(pedidoCreado)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/ActualizarPedido/{codPedido}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<ApiResultado> actualizarPedido(@PathVariable Long codPedido, @RequestParam Long codEstado){
        Pedido pedidoActualizado = pedidoService.actualizarPedido(codPedido, codEstado);

        ApiResultado response = ApiResultado.builder()
                .status(HttpStatus.OK.value())
                .message("Pedido " + pedidoActualizado.getCodpedido() + " actualizado")
                .data(pedidoActualizado)
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/EliminarPedido/{codPedido}")
    //@PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<?> eliminarPedido(@PathVariable Long codPedido){
        Pedido pedidoCancelado = pedidoService.eliminarPedido(codPedido);

        ApiResultado response = ApiResultado.builder()
                .status(HttpStatus.OK.value())
                .message("El pedido " + pedidoCancelado.getCodpedido() + " cancelado")
                .data(pedidoCancelado)
                .build();

        return ResponseEntity.ok(response);
    }
}
