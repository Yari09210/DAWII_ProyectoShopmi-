package pe.edu.cibertec.serviceproduct.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.serviceproduct.config.FeignClientConfig;
import pe.edu.cibertec.serviceproduct.dto.CategoriaResponseDTO;
import pe.edu.cibertec.serviceproduct.dto.SelectResponseDTO;
import java.util.List;

@FeignClient(name = "servicecatalog",
             contextId = "categoriaClient",
             url = "http://catalogo-service2:8088/categorias/public",
             configuration = FeignClientConfig.class)
public interface CategoriaClient {

    @GetMapping("/SelectCategorias")
    List<SelectResponseDTO> selectCategorias();

    @GetMapping("/BuscarCategoria/{codCategoria}")
    CategoriaResponseDTO buscarCategoria(@PathVariable Long codCategoria);
}
