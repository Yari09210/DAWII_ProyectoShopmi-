package pe.edu.cibertec.servicecatalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.commondto.dto.MarcaRequestDTO;
import pe.edu.cibertec.commondto.dto.MarcaResponseDTO;
import pe.edu.cibertec.commondto.dto.SelectResponseDTO;
import pe.edu.cibertec.servicecatalog.entity.Marca;
import pe.edu.cibertec.servicecatalog.mapper.MarcaMapper;
import pe.edu.cibertec.servicecatalog.service.MarcaService;
import java.util.List;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    private final MarcaService service;
    public MarcaController(MarcaService service) {
        this.service = service;
    }

    @GetMapping("/SelectMarcas")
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

    @GetMapping("/ListarMarcas")
    public ResponseEntity<List<MarcaResponseDTO>> listarMarcas() {
        List<MarcaResponseDTO> lista = service.listar().stream().map(MarcaMapper::toResponse).toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/BuscarMarca/{codMarca}")
    public ResponseEntity<MarcaResponseDTO> buscarMarca(@PathVariable Long codMarca) {
        Marca entity = service.buscarPorId(codMarca);
        return ResponseEntity.ok(MarcaMapper.toResponse(entity));
    }

    @PostMapping("/CrearMarca")
    public ResponseEntity<MarcaResponseDTO> crear(@RequestBody MarcaRequestDTO request) {
        Marca entity = MarcaMapper.fromRequest(request);
        Marca creada = service.crear(entity);
        return ResponseEntity.status(201).body(MarcaMapper.toResponse(creada));
    }

    @PutMapping("/ActualizarMarca/{codMarca}")
    public ResponseEntity<MarcaResponseDTO> actualizar(@PathVariable Long codMarca,
                                                       @RequestBody MarcaRequestDTO request) {
        Marca actualizada = service.actualizar(codMarca, MarcaMapper.fromRequest(request));
        return ResponseEntity.ok(MarcaMapper.toResponse(actualizada));
    }

    @DeleteMapping("/EliminarMarca/{codMarca}")
    public ResponseEntity<String> eliminar(@PathVariable Long codMarca) {
        if(!service.eliminar(codMarca)){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok("¡Éxito! Marca desactivada");
        }
    }
}
