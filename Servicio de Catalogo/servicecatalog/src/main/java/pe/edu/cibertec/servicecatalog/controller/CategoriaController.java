package pe.edu.cibertec.servicecatalog.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import pe.edu.cibertec.commondto.dto.CategoriaRequestDTO;
import pe.edu.cibertec.commondto.dto.CategoriaResponseDTO;
import pe.edu.cibertec.commondto.dto.SelectResponseDTO;
import pe.edu.cibertec.servicecatalog.entity.Categoria;
import pe.edu.cibertec.servicecatalog.handler.FileStorageHandler;
import pe.edu.cibertec.servicecatalog.mapper.CategoriaMapper;
import pe.edu.cibertec.servicecatalog.service.CategoriaService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;
    private final FileStorageHandler fileStorageHandler;

    public CategoriaController(CategoriaService service, FileStorageHandler fileStorageHandler) {
        this.service = service;
        this.fileStorageHandler = fileStorageHandler;
    }

    @GetMapping("/public/SelectCategorias")
    public ResponseEntity<List<SelectResponseDTO>> selectCategorias() {
        List<SelectResponseDTO> response = service.listar().stream()
                .map(cat -> {
                    SelectResponseDTO dto = new SelectResponseDTO();
                    dto.setValue(cat.getId());
                    dto.setName(cat.getNombre());
                    return dto;
                }).toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/public/ListarCategorias")
    public ResponseEntity<List<CategoriaResponseDTO>> listarCategorias() {
        List<CategoriaResponseDTO> response = service.listar().stream().map(CategoriaMapper::toResponse).toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/public/BuscarCategoria/{codCategoria}")
    public ResponseEntity<CategoriaResponseDTO> buscarCategoria(@PathVariable Long codCategoria) {
        Categoria categoria = service.buscarPorId(codCategoria);
        return ResponseEntity.ok(CategoriaMapper.toResponse(categoria));
    }

    @PostMapping(value = "/RegistrarCategoria", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<Map<String, String>> registrarCategoria(
            @RequestPart("categoria") String categoriaJson,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            CategoriaRequestDTO categoriaForm = objectMapper.readValue(categoriaJson, CategoriaRequestDTO.class);
            String nombreArchivo;

            if (imagen != null && !imagen.isEmpty()) {
                nombreArchivo = fileStorageHandler.guardarImagen(imagen, "categoria");
            } else {
                nombreArchivo = categoriaForm.getImgActual();
            }
            service.crear(CategoriaMapper.fromRequest(categoriaForm, nombreArchivo));
            return ResponseEntity.ok(Map.of("mensaje", "Categoria registrada exitosamente"));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Error al registrar la categoría: " + e.getMessage()));
        }
    }

    @PutMapping(value = "/ActualizarCategoria/{codCategoria}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<String> actualizarCategoria(
            @PathVariable Long codCategoria,
            @RequestPart("categoria") CategoriaRequestDTO categoriaForm,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        try {
            Categoria categoriaExistente = service.buscarPorId(codCategoria);
            String nombreArchivo = categoriaExistente.getImg(); // actual

            if (imagen != null && !imagen.isEmpty()) {
                if (nombreArchivo != null && !nombreArchivo.isBlank()) {
                    fileStorageHandler.eliminarImagen(nombreArchivo, "categoria");
                }
                nombreArchivo = fileStorageHandler.guardarImagen(imagen, "categoria");
            }

            Categoria categoriaActualizada = CategoriaMapper.fromRequest(categoriaForm, nombreArchivo);
            service.actualizar(codCategoria, categoriaActualizada);

            return ResponseEntity.ok("Categoría actualizada exitosamente");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error al actualizar la categoría: " + e.getMessage());
        }
    }

    @DeleteMapping("/CambiarEstadoCategoria/{codCategoria}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<Void> cambiarEstadoCategoria(@PathVariable Long codCategoria) {
        boolean resultado = service.cambiarEstado(codCategoria);
        return resultado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/EliminarCategoria/{codCategoria}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<String> eliminar(@PathVariable Long codCategoria) {
        boolean ok = service.eliminar(codCategoria);
        if (!ok) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("¡Éxito! Categoría desactivada");
    }
}
