package pe.edu.cibertec.serviceorder.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import pe.edu.cibertec.commondto.dto.ProductoResponseDTO;
import pe.edu.cibertec.serviceorder.config.FeignClientConfig;
import java.util.List;

@FeignClient( name = "serviceproduct",
              url = "http://localhost:8082/productos",
              configuration = FeignClientConfig.class)
public interface ProductoClient {

    @GetMapping("/ObtenerProductosPorId")
    ResponseEntity<List<ProductoResponseDTO>> obtenerProductosPorId(@RequestBody List<Long> codProductos);
}
