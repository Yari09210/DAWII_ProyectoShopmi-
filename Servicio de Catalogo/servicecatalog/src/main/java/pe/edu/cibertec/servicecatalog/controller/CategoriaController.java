package pe.edu.cibertec.servicecatalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.commondto.dto.CategoriaRequestDTO;
import pe.edu.cibertec.commondto.dto.CategoriaResponseDTO;
import pe.edu.cibertec.commondto.dto.SelectResponseDTO;
import pe.edu.cibertec.servicecatalog.entity.Categoria;
import pe.edu.cibertec.servicecatalog.mapper.CategoriaMapper;
import pe.edu.cibertec.servicecatalog.service.CategoriaService;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping("/SelectCategorias")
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

    @GetMapping("/ListarCategorias")
    public ResponseEntity<List<CategoriaResponseDTO>> listarCategorias() {
        List<CategoriaResponseDTO> response = service.listar().stream()
                .map(CategoriaMapper::toResponse)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/BuscarCategoria/{codCategoria}")
    public ResponseEntity<CategoriaResponseDTO> buscarCategoria(@PathVariable Long codCategoria) {
        Categoria categoria = service.buscarPorId(codCategoria);
        return ResponseEntity.ok(CategoriaMapper.toResponse(categoria));
    }

    @PostMapping("/CrearCategoria")
    public ResponseEntity<CategoriaResponseDTO> crear(@RequestBody CategoriaRequestDTO request) {
        Categoria entity = CategoriaMapper.fromRequest(request);
        Categoria creada = service.crear(entity);
        return ResponseEntity.status(201).body(CategoriaMapper.toResponse(creada));
    }

    @PutMapping("/ActualizarCategoria/{codCategoria}")
    public ResponseEntity<CategoriaResponseDTO> actualizar(@PathVariable Long codCategoria,
                                                           @RequestBody CategoriaRequestDTO request) {

        Categoria actualizada = service.actualizar(codCategoria, CategoriaMapper.fromRequest(request));
        return ResponseEntity.ok(CategoriaMapper.toResponse(actualizada));
    }

    @DeleteMapping("/EliminarCategoria/{codCategoria}")
    public ResponseEntity<String> eliminar(@PathVariable Long codCategoria) {
        if(!service.eliminar(codCategoria)){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok("¡Éxito! Categoría desactivada");
        }
    }

}
