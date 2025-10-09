package pe.edu.cibertec.serviceproduct.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.commondto.dto.MarcaResponseDTO;

@FeignClient(name = "servicecatalog", url = "http://localhost:8082/marcas")
public interface MarcaClient {

    @GetMapping("/BuscarMarca/{codMarca}")
    ResponseEntity<MarcaResponseDTO> buscarMarca(@PathVariable Long codMarca);
}
