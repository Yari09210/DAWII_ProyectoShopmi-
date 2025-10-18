package pe.edu.cibertec.serviceproduct.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.commondto.dto.MarcaResponseDTO;
import pe.edu.cibertec.commondto.dto.SelectResponseDTO;
import pe.edu.cibertec.serviceproduct.config.FeignClientConfig;
import java.util.List;

@FeignClient(name = "servicecatalog",
             contextId = "marcaClient",
             url = "http://localhost:8082/marcas/public",
             configuration = FeignClientConfig.class)
public interface MarcaClient {

    @GetMapping("/SelectMarcas")
    ResponseEntity<List<SelectResponseDTO>> selectMarcas();

    @GetMapping("/BuscarMarca/{codMarca}")
    ResponseEntity<MarcaResponseDTO> buscarMarca(@PathVariable Long codMarca);
}
