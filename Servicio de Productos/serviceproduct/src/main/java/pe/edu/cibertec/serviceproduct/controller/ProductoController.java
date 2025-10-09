package pe.edu.cibertec.serviceproduct.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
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

    //Listar todos los productos
    @GetMapping("/listarProductos")
    public ResponseEntity<List<Producto>> obtenerProductos(){
        return ResponseEntity.of(Optional.ofNullable(productoService.obtenerProductos()));
    }

    @GetMapping("/ListarPorCategoria/{codCategoria}")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerProductosPorCategoria(@PathVariable Long codCategoria){
        List<SelectResponseDTO> listaCategorias = categoriaClient.selectCategorias().getBody();
        List<SelectResponseDTO> listaMarcas = marcaClient.selectMarcas().getBody();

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

    @GetMapping("/ListarTop5ProductosMasBaratos")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerTop5ProductosMasBaratos(){
        List<SelectResponseDTO> listaCategorias = categoriaClient.selectCategorias().getBody();
        List<SelectResponseDTO> listaMarcas = marcaClient.selectMarcas().getBody();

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

    @GetMapping("/ObtenerProductosPorId")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerProductosPorId(@RequestBody List<Long> codProductos) {
        List<SelectResponseDTO> listaCategorias = categoriaClient.selectCategorias().getBody();
        List<SelectResponseDTO> listaMarcas = marcaClient.selectMarcas().getBody();

        List<ProductoResponseDTO> listaProductos = productoService.buscarProductosPorId(codProductos).stream().map(producto -> {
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
    @GetMapping("/ObtenerProducto/{codProducto}")
    public ResponseEntity<ProductoResponseDTO> obtenerProducto(@PathVariable Long codProducto) {
        Optional<Producto> productoOpt = productoService.buscarProductoPorId(codProducto);

        if(productoOpt.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        Producto producto = productoOpt.get();

        String nomCategoria = Optional.ofNullable(categoriaClient.buscarCategoria(producto.getCodcategoria()))
                .map(ResponseEntity::getBody)
                .map(CategoriaResponseDTO::getNomcategoria)
                .orElse("Categoría desconocida");

        String nombreMarca = Optional.ofNullable(marcaClient.buscarMarca(producto.getCodmarca()))
                .map(ResponseEntity::getBody)
                .map(MarcaResponseDTO::getNombremarca)
                .orElse("Marca desconocida");

        return ResponseEntity.ok(ProductoMapper.entityToResponseDTO(producto, nomCategoria, nombreMarca));
    }

    //Guardar producto nuevo
    @PostMapping( value = "/RegistrarProducto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> registrarProducto(@RequestPart("producto") ProductoRequestDTO productoForm,
                                                    @RequestPart(value = "imagen", required = false) MultipartFile imagen){
        try {
            if (productoForm == null) {
                return ResponseEntity.badRequest().body("¡Error! Ingrese datos válidos.");
            }
            String nombreArchivo = null;

            if (imagen != null && !imagen.isEmpty()) {
                nombreArchivo = fileStorageHandler.guardarImagen(imagen);
            } else {
                // Si no se envía imagen nueva, usa la existente
                nombreArchivo = productoForm.getImgActual();
            }

            productoService.guardarProducto(ProductoMapper.requestDTOToEntity(productoForm, nombreArchivo));
            return ResponseEntity.ok("Producto registrado exitosamente");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error al registrar el producto: " + e.getMessage());
        }
    }

    //Actualizar un producto por su Id
    @PutMapping( value = "/ActualizarProducto/{codProducto}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE )
    public ResponseEntity<String> actualizarProducto(@PathVariable Long codProducto,
                                                     @RequestPart("producto") ProductoRequestDTO productoForm,
                                                     @RequestParam(value = "imagen", required = false) MultipartFile imagen){
        try {
            if (productoForm == null) {
                return ResponseEntity.badRequest().body("¡Error! Ingrese datos válidos.");
            }
            Producto productoExistente = productoService.buscarProductoPorId(codProducto).orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            String nombreArchivo = productoExistente.getImgproducto();

            if (imagen != null && !imagen.isEmpty()) {
                fileStorageHandler.eliminarImagen(productoExistente.getImgproducto());
                nombreArchivo = fileStorageHandler.guardarImagen(imagen);
            }

            Producto productoActualizar = ProductoMapper.requestDTOToEntity(productoForm, nombreArchivo);
            productoService.actualizarProducto(codProducto, productoActualizar);
            return ResponseEntity.ok("Producto actualizado exitosamente");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error al actualizar el producto: " + e.getMessage());
        }
    }

    //Desactivar estado(Habilitado - Deshabilitado) de un producto por su Id
    @DeleteMapping("/CambiarEstadoProducto/{codProducto}")
    public ResponseEntity<Void> cambiarEstadoProducto(@PathVariable Long codProducto){
        boolean resultado = productoService.cambiarEstadoProducto(codProducto);
        return resultado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
