package pe.edu.cibertec.serviceorder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.cibertec.serviceorder.dto.SelectResponseDTO;
import pe.edu.cibertec.serviceorder.service.EstadoPedidoService;
import java.util.List;

@RestController
@RequestMapping("/estados")
public class EstadoPedidoController {

    @Autowired
    private EstadoPedidoService service;

    @GetMapping("/SelectEstados")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<List<SelectResponseDTO>> selectEstados(){
        List<SelectResponseDTO> listaEstados = service.findAll()
                .stream().map(estadoPedido -> {
                               SelectResponseDTO dto = new SelectResponseDTO();
                               dto.setValue(estadoPedido.getCodEstado());
                               dto.setName(estadoPedido.getNomEstado());
                               return dto;
        }).toList();

        return ResponseEntity.ok(listaEstados);
    }

    @GetMapping("/obtenerEstado/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<SelectResponseDTO> obtenerEstadoPorId(@PathVariable Long id){
        return service.findById(id)
                .map(estadoPedido -> {
                    SelectResponseDTO dto = new SelectResponseDTO();
                    dto.setValue(estadoPedido.getCodEstado());
                    dto.setName(estadoPedido.getNomEstado());
                    return ResponseEntity.ok(dto);
                })
                .orElseGet(()-> ResponseEntity.notFound().build());
    }
}
