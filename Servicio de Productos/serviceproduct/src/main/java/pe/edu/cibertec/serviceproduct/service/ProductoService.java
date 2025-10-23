package pe.edu.cibertec.serviceproduct.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pe.edu.cibertec.serviceproduct.dto.*;
import pe.edu.cibertec.serviceproduct.feign.CategoriaClient;
import pe.edu.cibertec.serviceproduct.feign.MarcaClient;
import pe.edu.cibertec.serviceproduct.handler.FileStorageHandler;
import pe.edu.cibertec.serviceproduct.mapper.ProductoMapper;
import pe.edu.cibertec.serviceproduct.model.Producto;
import pe.edu.cibertec.serviceproduct.repository.ProductoRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaClient categoriaClient;
    private final MarcaClient marcaClient;
    private final FileStorageHandler fileStorageHandler;

    public List<ProductoResponseDTO> obtenerProductosPorCategoriaFiltrado(
            Long codCategoria, Long codMarca, String descripcion, Double precioMin, Double precioMax) {

        List<SelectResponseDTO> categorias = categoriaClient.selectCategorias();
        List<SelectResponseDTO> marcas = marcaClient.selectMarcas();

        return productoRepository
                .filtrarProductosPorCategoria(codCategoria, codMarca, descripcion, precioMin, precioMax)
                .stream()
                .map(p -> mapToResponse(p, categorias, marcas))
                .toList();
    }

    public List<ProductoResponseDTO> obtenerTop5ProductosMasBaratos() {
        List<SelectResponseDTO> categorias = categoriaClient.selectCategorias();
        List<SelectResponseDTO> marcas = marcaClient.selectMarcas();

        return productoRepository.findTop5ByOrderByPreuniAsc().stream()
                .map(p -> mapToResponse(p, categorias, marcas))
                .toList();
    }

    public ProductoResponseDTO obtenerProductoPorId(Long codProducto) {
        Producto producto = productoRepository.findById(codProducto)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));

        String nomCategoria = Optional.ofNullable(categoriaClient.buscarCategoria(producto.getCodcategoria()))
                .map(CategoriaResponseDTO::getNomcategoria)
                .orElse("Categoría desconocida");

        String nombreMarca = Optional.ofNullable(marcaClient.buscarMarca(producto.getCodmarca()))
                .map(MarcaResponseDTO::getNombremarca)
                .orElse("Marca desconocida");

        return ProductoMapper.entityToResponseDTO(producto, nomCategoria, nombreMarca);
    }

    public boolean verificarStockProducto(Long codProducto, int cantidad){
        Producto existente = productoRepository.findById(codProducto)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));
        return (existente.getStock() >= cantidad);
    }

    public void actualizarStockProducto(Long id, int cantidad){
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));
        existente.setStock(existente.getStock() - cantidad);
        productoRepository.save(existente);
    }

    public ApiResultado guardarProducto(String productoJson, MultipartFile imagen) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            ProductoRequestDTO dto = objectMapper.readValue(productoJson, ProductoRequestDTO.class);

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

            Producto producto = ProductoMapper.requestDTOToEntity(dto, nombreArchivo);
            Producto guardado = productoRepository.save(producto);

            String mensaje = imagenGuardada ?
                    "Producto registrado con éxito." :
                    "Producto registrado con éxito. No se pudo guardar la imagen.";

            return ApiResultado.builder()
                    .status(HttpStatus.CREATED.value())
                    .message(mensaje)
                    .data(guardado)
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return ApiResultado.builder()
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error al registrar el producto: " + e.getMessage())
                    .data(null)
                    .build();
        }
    }

    public ApiResultado actualizarProducto(String productoJson, MultipartFile imagen) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            ProductoRequestDTO dto = objectMapper.readValue(productoJson, ProductoRequestDTO.class);

            Producto existente = productoRepository.findById(dto.getCodProducto())
                    .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));

            String nombreArchivo = existente.getImgproducto();

            if (imagen != null && !imagen.isEmpty()) {
                fileStorageHandler.eliminarImagen(existente.getImgproducto());
                nombreArchivo = fileStorageHandler.guardarImagen(imagen);
            }

            Producto actualizado = ProductoMapper.requestDTOToEntity(dto, nombreArchivo);
            actualizado = productoRepository.save(actualizado);

            return ApiResultado.builder()
                    .status(HttpStatus.OK.value())
                    .message("Producto actualizado correctamente.")
                    .data(actualizado)
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return ApiResultado.builder()
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error al actualizar el producto: " + e.getMessage())
                    .data(null)
                    .build();
        }
    }

    public ApiResultado cambiarEstadoProducto(Long id) {
        Optional<Producto> optionalProducto = productoRepository.findById(id);

        if (optionalProducto.isEmpty()) {
            return ApiResultado.builder()
                    .status(HttpStatus.NOT_FOUND.value())
                    .message("Producto no encontrado.")
                    .data(null)
                    .build();
        }

        Producto producto = optionalProducto.get();
        producto.setEstproducto(!producto.isEstproducto());
        producto.setFechaactualiza(LocalDateTime.now());
        productoRepository.save(producto);

        return ApiResultado.builder()
                .status(HttpStatus.OK.value())
                .message("Estado del producto actualizado.")
                .data(Map.of("codProducto", id))
                .build();
    }

    private ProductoResponseDTO mapToResponse(Producto p, List<SelectResponseDTO> categorias, List<SelectResponseDTO> marcas) {
        String nomCategoria = categorias.stream()
                .filter(cat -> cat.getValue().equals(p.getCodcategoria()))
                .map(SelectResponseDTO::getName)
                .findFirst()
                .orElse("Sin categoría");

        String nombreMarca = marcas.stream()
                .filter(mar -> mar.getValue().equals(p.getCodmarca()))
                .map(SelectResponseDTO::getName)
                .findFirst()
                .orElse("Sin marca");

        return ProductoMapper.entityToResponseDTO(p, nomCategoria, nombreMarca);
    }
}
