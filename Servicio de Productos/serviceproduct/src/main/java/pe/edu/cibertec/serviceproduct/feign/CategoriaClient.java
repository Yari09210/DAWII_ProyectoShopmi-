package pe.edu.cibertec.serviceproduct.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.commondto.dto.CategoriaResponseDTO;

@FeignClient(name = "servicecatalog", url = "http://localhost:8082/categorias")
public interface CategoriaClient {

    @GetMapping("/BuscarCategoria/{codCategoria}")
    ResponseEntity<CategoriaResponseDTO> buscarCategoria(@PathVariable Long codCategoria);
}
