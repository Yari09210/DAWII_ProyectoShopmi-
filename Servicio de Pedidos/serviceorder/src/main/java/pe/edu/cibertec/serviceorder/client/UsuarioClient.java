package pe.edu.cibertec.serviceorder.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.commondto.dto.UsuarioResponseDTO;
import pe.edu.cibertec.serviceorder.config.FeignClientConfig;
import java.util.List;

@FeignClient(
        name = "security",
        url = "http://localhost:8081/users",
        configuration = FeignClientConfig.class
)
public interface UsuarioClient {

    @GetMapping("/findById/{id}")
    ResponseEntity<UsuarioResponseDTO> findById(@PathVariable Long id);
    @GetMapping("/findAll")
    ResponseEntity<List<UsuarioResponseDTO>> findAll();
}
