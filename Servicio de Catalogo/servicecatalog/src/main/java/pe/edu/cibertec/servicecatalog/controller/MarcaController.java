package pe.edu.cibertec.servicecatalog.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import pe.edu.cibertec.commondto.dto.MarcaRequestDTO;
import pe.edu.cibertec.commondto.dto.MarcaResponseDTO;
import pe.edu.cibertec.commondto.dto.SelectResponseDTO;
import pe.edu.cibertec.servicecatalog.entity.Marca;
import pe.edu.cibertec.servicecatalog.handler.FileStorageHandler;
import pe.edu.cibertec.servicecatalog.mapper.MarcaMapper;
import pe.edu.cibertec.servicecatalog.service.MarcaService;
import java.util.List;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    private final MarcaService service;
    private final FileStorageHandler fileStorageHandler;

    public MarcaController(MarcaService service, FileStorageHandler fileStorageHandler) {
        this.service = service;
        this.fileStorageHandler = fileStorageHandler;
    }
    @GetMapping("/public/SelectMarcas")
    public ResponseEntity<List<SelectResponseDTO>> selectMarcas() {
        List<SelectResponseDTO> lista = service.listar().stream()
                .map(m -> {
                    SelectResponseDTO dto = new SelectResponseDTO();
                    dto.setValue(m.getId());
                    dto.setName(m.getNombre());
                    return dto;
                }).toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/public/ListarMarcas")
    public ResponseEntity<List<MarcaResponseDTO>> listarMarcas() {
        List<MarcaResponseDTO> lista = service.listar().stream().map(MarcaMapper::toResponse).toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/public/BuscarMarca/{codMarca}")
    public ResponseEntity<MarcaResponseDTO> buscarMarca(@PathVariable Long codMarca) {
        Marca entity = service.buscarPorId(codMarca);
        return ResponseEntity.ok(MarcaMapper.toResponse(entity));
    }

    @PostMapping(value = "/RegistrarMarca", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<String> crearMarca(
            @RequestPart("marca") MarcaRequestDTO request,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        try {
            String nombreArchivo;

            if (imagen != null && !imagen.isEmpty()) {
                nombreArchivo = fileStorageHandler.guardarImagen(imagen, "marca");
            } else {
                // usa la del DTO o placeholder
                String img = request.getImgmarca();
                nombreArchivo = (img != null && !img.isBlank()) ? img : "placeholder.webp";
            }

            Marca nueva = MarcaMapper.fromRequest(request, nombreArchivo);
            service.crear(nueva);
            return ResponseEntity.ok("Marca registrada exitosamente");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error al registrar la marca: " + e.getMessage());
        }
    }

    @PutMapping(value = "/ActualizarMarca/{codMarca}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<String> actualizarMarca(
            @PathVariable Long codMarca,
            @RequestPart("marca") MarcaRequestDTO request,
            @RequestPart(value = "imagen", required = false) MultipartFile imagen) {
        try {
            Marca existente = service.buscarPorId(codMarca);
            String nombreArchivo = existente.getImg();

            if (imagen != null && !imagen.isEmpty()) {
                if (nombreArchivo != null && !nombreArchivo.isBlank()) {
                    fileStorageHandler.eliminarImagen(nombreArchivo, "marca");
                }
                nombreArchivo = fileStorageHandler.guardarImagen(imagen, "marca");
            }

            Marca actualizada = MarcaMapper.fromRequest(request, nombreArchivo);
            service.actualizar(codMarca, actualizada);
            return ResponseEntity.ok("Marca actualizada exitosamente");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error al actualizar la marca: " + e.getMessage());
        }
    }

    @DeleteMapping("/EliminarMarca/{codMarca}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<String> eliminar(@PathVariable Long codMarca) {
        if(!service.eliminar(codMarca)){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok("¡Éxito! Marca desactivada");
        }
    }
}
