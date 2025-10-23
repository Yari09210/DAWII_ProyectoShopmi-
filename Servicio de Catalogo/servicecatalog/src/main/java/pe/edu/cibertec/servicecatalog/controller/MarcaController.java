package pe.edu.cibertec.servicecatalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.servicecatalog.dto.MarcaResponseDTO;
import pe.edu.cibertec.servicecatalog.dto.SelectResponseDTO;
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
}
