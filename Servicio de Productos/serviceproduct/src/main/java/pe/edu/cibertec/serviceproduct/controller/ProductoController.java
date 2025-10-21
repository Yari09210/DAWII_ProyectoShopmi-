package pe.edu.cibertec.serviceproduct.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import pe.edu.cibertec.commondto.dto.*;
import pe.edu.cibertec.serviceproduct.feign.CategoriaClient;
import pe.edu.cibertec.serviceproduct.feign.MarcaClient;
import pe.edu.cibertec.serviceproduct.handler.FileStorageHandler;
import pe.edu.cibertec.serviceproduct.mapper.ProductoMapper;
import pe.edu.cibertec.serviceproduct.model.Producto;
import pe.edu.cibertec.serviceproduct.service.ProductoService;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    @Autowired
    private final ProductoService productoService;
    @Autowired
    private final FileStorageHandler fileStorageHandler;
    @Autowired
    private final CategoriaClient categoriaClient;
    @Autowired
    private final MarcaClient marcaClient;

    @GetMapping("/public/ListarPorCategoria/{codCategoria}")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerProductosPorCategoria(@PathVariable Long codCategoria){
        List<SelectResponseDTO> listaCategorias = categoriaClient.selectCategorias();
        List<SelectResponseDTO> listaMarcas = marcaClient.selectMarcas();

        List<ProductoResponseDTO> listaProductos = productoService.obtenerProductosPorCategoria(codCategoria).stream().map(producto -> {
                                                   String nomCategoria = listaCategorias.stream()
                                                            .filter(cat -> cat.getValue().equals(producto.getCodcategoria()))
                                                            .map(SelectResponseDTO::getName)
                                                            .findFirst()
                                                            .orElse("Sin categoría");
                                                   String nombreMarca = listaMarcas.stream()
                                                            .filter(mar -> mar.getValue().equals(producto.getCodmarca()))
                                                            .map(SelectResponseDTO::getName)
                                                            .findFirst()
                                                            .orElse("Sin marca");
                                                   return ProductoMapper.entityToResponseDTO(producto, nomCategoria, nombreMarca);
        }).toList();
        return ResponseEntity.ok(listaProductos);
    }

    @GetMapping("/public/ListarTop5ProductosMasBaratos")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerTop5ProductosMasBaratos(){
        List<SelectResponseDTO> listaCategorias = categoriaClient.selectCategorias();
        List<SelectResponseDTO> listaMarcas = marcaClient.selectMarcas();

        List<ProductoResponseDTO> listaProductos = productoService.obtenerTop5ProductosMasBaratos().stream().map(producto -> {
                             String nomCategoria = listaCategorias.stream()
                                        .filter(cat -> cat.getValue().equals(producto.getCodcategoria()))
                                        .map(SelectResponseDTO::getName)
                                        .findFirst()
                                        .orElse("Sin categoría");
                             String nombreMarca = listaMarcas.stream()
                                        .filter(mar -> mar.getValue().equals(producto.getCodmarca()))
                                        .map(SelectResponseDTO::getName)
                                        .findFirst()
                                        .orElse("Sin marca");
                                return ProductoMapper.entityToResponseDTO(producto, nomCategoria, nombreMarca);
        }).toList();
        return ResponseEntity.ok(listaProductos);
    }

    //Obtener un producto por su Id
    @GetMapping("/public/ObtenerProducto/{codProducto}")
    public ResponseEntity<ProductoResponseDTO> obtenerProducto(@PathVariable Long codProducto) {
        Optional<Producto> productoOpt = productoService.buscarProductoPorId(codProducto);

        if(productoOpt.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        Producto producto = productoOpt.get();

        String nomCategoria = Optional.ofNullable(categoriaClient.buscarCategoria(producto.getCodcategoria()))
                .map(CategoriaResponseDTO::getNomcategoria)
                .orElse("Categoría desconocida");

        String nombreMarca = Optional.ofNullable(marcaClient.buscarMarca(producto.getCodmarca()))
                .map(MarcaResponseDTO::getNombremarca)
                .orElse("Marca desconocida");
        return ResponseEntity.ok(ProductoMapper.entityToResponseDTO(producto, nomCategoria, nombreMarca));
    }

    //Verificar stock
    @GetMapping("/VerificarStock/{codProducto}/{cantidad}")
    //@PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')") - Sin restriccion por rol
    public ResponseEntity<Boolean> verificarStockProducto(@PathVariable Long codProducto, @PathVariable int cantidad){
        Producto producto = productoService.buscarProductoPorId(codProducto).orElse(null);
        if(producto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(producto.getStock() >= cantidad);
    }

    //Guardar producto nuevo
    @PostMapping(value = "/RegistrarProducto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<ApiResultado> registrarProducto(
            @RequestPart("producto") String productoJson,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            ProductoRequestDTO productoForm = objectMapper.readValue(productoJson, ProductoRequestDTO.class);

            String nombreArchivo = "imgfallback.jpg";
            boolean imagenGuardada = true;

            if (imagen != null && !imagen.isEmpty()) {
                try {
                    nombreArchivo = fileStorageHandler.guardarImagen(imagen);
                } catch (Exception e) {
                    imagenGuardada = false;
                    System.err.println("Error al guardar imagen: " + e.getMessage());
                }
            }
            // Guardar producto
            Producto productoGuardado = productoService.guardarProducto(
                    ProductoMapper.requestDTOToEntity(productoForm, nombreArchivo)
            );
            // Mensaje de respuesta condicional
            String mensaje = imagenGuardada
                    ? "Producto registrado"
                    : "Producto registrado. No se pudo guardar la imagen.";

            ApiResultado resultado = ApiResultado.builder()
                    .status(HttpStatus.CREATED.value())
                    .message(mensaje)
                    .data(productoGuardado)
                    .build();

            return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
        } catch (Exception e) {
            e.printStackTrace();
            ApiResultado error = ApiResultado.builder()
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error al registrar el producto: " + e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    //Actualizar un producto por su Id
    @PutMapping(value = "/ActualizarProducto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<ApiResultado> actualizarProducto(
            @RequestPart("producto") String productoJson,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            ProductoRequestDTO productoForm = objectMapper.readValue(productoJson, ProductoRequestDTO.class);
            Producto productoExistente = productoService.buscarProductoPorId(productoForm.getCodProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            String nombreArchivo = productoExistente.getImgproducto();

            if (imagen != null && !imagen.isEmpty()) {
                fileStorageHandler.eliminarImagen(productoExistente.getImgproducto());
                nombreArchivo = fileStorageHandler.guardarImagen(imagen);
            }

            Producto productoActualizar = ProductoMapper.requestDTOToEntity(productoForm, nombreArchivo);
            Producto actualizado = productoService.actualizarProducto(productoActualizar);

            ApiResultado resultado = ApiResultado.builder()
                    .status(HttpStatus.OK.value())
                    .message("Producto " + actualizado.getCodproducto() + "actualizado")
                    .data(actualizado)
                    .build();

            return ResponseEntity.ok(resultado);

        } catch (Exception e) {
            e.printStackTrace();
            ApiResultado error = ApiResultado.builder()
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error al actualizar el producto: " + e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    //Desactivar estado(Habilitado - Deshabilitado) de un producto por su Id
    @PatchMapping("/CambiarEstadoProducto/{codProducto}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<ApiResultado> cambiarEstadoProducto(@PathVariable Long codProducto) {
        boolean resultado = productoService.cambiarEstadoProducto(codProducto);

        if (resultado) {
            ApiResultado ok = ApiResultado.builder()
                    .status(HttpStatus.OK.value())
                    .message("Estado del producto actualizado")
                    .data(Map.of("codProducto", codProducto))
                    .build();
            return ResponseEntity.ok(ok);
        } else {
            ApiResultado error = ApiResultado.builder()
                    .status(HttpStatus.NOT_FOUND.value())
                    .message("Producto no encontrado.")
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}
