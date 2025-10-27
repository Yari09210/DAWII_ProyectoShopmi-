package pe.edu.cibertec.serviceproduct.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.serviceproduct.config.FeignClientConfig;
import pe.edu.cibertec.serviceproduct.dto.MarcaResponseDTO;
import pe.edu.cibertec.serviceproduct.dto.SelectResponseDTO;

import java.util.List;

@FeignClient(name = "servicecatalog",
             contextId = "marcaClient",
             url = "http://catalogo-service2:8088/marcas/public",
             configuration = FeignClientConfig.class)
public interface MarcaClient {

    @GetMapping("/SelectMarcas")
    List<SelectResponseDTO> selectMarcas();

    @GetMapping("/BuscarMarca/{codMarca}")
    MarcaResponseDTO buscarMarca(@PathVariable Long codMarca);
}
