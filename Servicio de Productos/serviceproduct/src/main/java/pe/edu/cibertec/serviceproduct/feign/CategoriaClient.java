package pe.edu.cibertec.serviceproduct.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.commondto.dto.CategoriaResponseDTO;
import pe.edu.cibertec.commondto.dto.SelectResponseDTO;
import pe.edu.cibertec.serviceproduct.config.FeignClientConfig;
import java.util.List;

@FeignClient(name = "servicecatalog",
             contextId = "categoriaClient",
             url = "http://localhost:8082/categorias/public",
             configuration = FeignClientConfig.class)
public interface CategoriaClient {

    @GetMapping("/SelectCategorias")
    ResponseEntity<List<SelectResponseDTO>> selectCategorias();

    @GetMapping("/BuscarCategoria/{codCategoria}")
    ResponseEntity<CategoriaResponseDTO> buscarCategoria(@PathVariable Long codCategoria);
}
