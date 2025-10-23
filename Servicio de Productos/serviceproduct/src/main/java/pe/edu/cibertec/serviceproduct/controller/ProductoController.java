package pe.edu.cibertec.serviceproduct.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import pe.edu.cibertec.serviceproduct.dto.ApiResultado;
import pe.edu.cibertec.serviceproduct.dto.ProductoResponseDTO;
import pe.edu.cibertec.serviceproduct.service.ProductoService;
import java.util.List;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    @Autowired
    private final ProductoService productoService;

    @GetMapping("/public/ListarPorCategoria/{codCategoria}")
    public ResponseEntity<List<ProductoResponseDTO>> listarPorCategoria(
            @PathVariable Long codCategoria,
            @RequestParam(required = false) Long codMarca,
            @RequestParam(required = false) String descripcion,
            @RequestParam(required = false) Double precioMin,
            @RequestParam(required = false) Double precioMax) {

        return ResponseEntity.ok(
                productoService.obtenerProductosPorCategoriaFiltrado(codCategoria, codMarca, descripcion, precioMin, precioMax)
        );
    }

    @GetMapping("/public/ListarTop5ProductosMasBaratos")
    public ResponseEntity<List<ProductoResponseDTO>> listarTop5() {
        return ResponseEntity.ok(productoService.obtenerTop5ProductosMasBaratos());
    }

    @GetMapping("/public/ObtenerProducto/{codProducto}")
    public ResponseEntity<ProductoResponseDTO> obtenerProducto(@PathVariable Long codProducto) {
        return ResponseEntity.ok(productoService.obtenerProductoPorId(codProducto));
    }

    @GetMapping("/VerificarStock/{codProducto}/{cantidad}")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<Boolean> verificarStockProducto(@PathVariable Long codProducto, @PathVariable int cantidad){
        return ResponseEntity.ok(productoService.verificarStockProducto(codProducto, cantidad));
    }

    @PostMapping(value = "/RegistrarProducto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<ApiResultado> registrarProducto(
            @RequestPart("producto") String productoJson,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {

        ApiResultado resultado = productoService.guardarProducto(productoJson, imagen);
        return ResponseEntity.status(resultado.getStatus()).body(resultado);
    }

    @PutMapping(value = "/ActualizarProducto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<ApiResultado> actualizarProducto(
            @RequestPart("producto") String productoJson,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {

        ApiResultado resultado = productoService.actualizarProducto(productoJson, imagen);
        return ResponseEntity.status(resultado.getStatus()).body(resultado);
    }

    @PatchMapping("/CambiarEstadoProducto/{codProducto}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<ApiResultado> cambiarEstado(@PathVariable Long codProducto) {
        ApiResultado resultado = productoService.cambiarEstadoProducto(codProducto);
        return ResponseEntity.status(resultado.getStatus()).body(resultado);
    }
}
