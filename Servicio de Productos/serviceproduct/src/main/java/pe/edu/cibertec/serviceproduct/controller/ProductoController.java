package pe.edu.cibertec.serviceproduct.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.commondto.dto.ProductoFormRequestDTO;
import pe.edu.cibertec.commondto.dto.ProductoResponseDTO;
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
        List<ProductoResponseDTO> listaProductos = productoService.obtenerProductosPorCategoria(codCategoria).stream().map(producto -> {
                                                   String nomCategoria = categoriaClient.buscarCategoria(producto.getCodcategoria()).getBody().getNomcategoria();
                                                   String nombreMarca = marcaClient.buscarMarca(producto.getCodmarca()).getBody().getNombremarca();
                                                   return ProductoMapper.entityToResponseDTO(producto, nomCategoria, nombreMarca);
        }).toList();

        return ResponseEntity.ok(listaProductos);
    }

    @GetMapping("/ListarTop5ProductosMasBaratos")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerTop5ProductosMasBaratos(){
        List<ProductoResponseDTO> listaProductos = productoService.obtenerTop5ProductosMasBaratos().stream().map(producto -> {
            String nomCategoria = categoriaClient.buscarCategoria(producto.getCodcategoria()).getBody().getNomcategoria();
            String nombreMarca = marcaClient.buscarMarca(producto.getCodmarca()).getBody().getNombremarca();
            return ProductoMapper.entityToResponseDTO(producto, nomCategoria, nombreMarca);
        }).toList();
        return ResponseEntity.ok(listaProductos);
    }

    //Obtener un producto por su Id
    @GetMapping("/ObtenerProducto/{codProducto}")
    public ResponseEntity<ProductoResponseDTO> obtenerProducto(@PathVariable Long codProducto) {
        Optional<Producto> producto = productoService.buscarProductoPorId(codProducto);

        if(producto.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        String nomCategoria = categoriaClient.buscarCategoria(producto.get().getCodcategoria()).getBody().getNomcategoria();
        String nombreMarca = marcaClient.buscarMarca(producto.get().getCodmarca()).getBody().getNombremarca();
        return ResponseEntity.ok(ProductoMapper.entityToResponseDTO(producto.get(), nomCategoria, nombreMarca));
    }

    //Guardar producto nuevo
    @PostMapping("/RegistrarProducto")
    public ResponseEntity<String> registrarProducto(@ModelAttribute ProductoFormRequestDTO productoForm){
        try {
            if (productoForm == null) {
                return ResponseEntity.badRequest().body("¡Error! Ingrese datos válidos.");
            }
            String nombreArchivo = fileStorageHandler.guardarImagen(productoForm.getImgProducto());
            productoService.guardarProducto(ProductoMapper.requestDTOToEntity(productoForm, nombreArchivo));
            return ResponseEntity.ok("Producto registrado exitosamente");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error al registrar el producto: " + e.getMessage());
        }
    }

    //Actualizar un producto por su Id
    @PutMapping("/ActualizarProducto/{codProducto}")
    public ResponseEntity<String> actualizarProducto(@PathVariable Long codProducto, @ModelAttribute ProductoFormRequestDTO productoForm){
        try {
            if (productoForm == null) {
                return ResponseEntity.badRequest().body("¡Error! Ingrese datos válidos.");
            }
            Producto productoExistente = productoService.buscarProductoPorId(codProducto).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
            String nombreArchivo = productoExistente.getImgproducto();

            if(productoForm.getImgProducto() != null && !productoForm.getImgProducto().isEmpty()){
                fileStorageHandler.eliminarImagen(productoExistente.getImgproducto());
                nombreArchivo = fileStorageHandler.guardarImagen(productoForm.getImgProducto());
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
