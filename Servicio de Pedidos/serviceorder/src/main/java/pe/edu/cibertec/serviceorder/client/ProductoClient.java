package pe.edu.cibertec.serviceorder.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.serviceorder.config.FeignClientConfig;
import pe.edu.cibertec.serviceorder.dto.ProductoResponseDTO;

@FeignClient( name = "serviceproduct",
              url = "http://productos-service2:8089/productos",
              configuration = FeignClientConfig.class)
public interface ProductoClient {
    @GetMapping("/VerificarStock/{codProducto}/{cantidad}")
    Boolean verificarStockProducto(@PathVariable Long codProducto, @PathVariable int cantidad);
    @GetMapping("/public/ObtenerProducto/{codProducto}")
    ProductoResponseDTO obtenerProducto(@PathVariable Long codProducto);
}
