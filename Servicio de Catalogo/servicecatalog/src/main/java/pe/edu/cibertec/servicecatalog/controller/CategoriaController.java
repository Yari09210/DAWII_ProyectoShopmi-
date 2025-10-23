package pe.edu.cibertec.servicecatalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.servicecatalog.dto.CategoriaResponseDTO;
import pe.edu.cibertec.servicecatalog.dto.SelectResponseDTO;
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
}
