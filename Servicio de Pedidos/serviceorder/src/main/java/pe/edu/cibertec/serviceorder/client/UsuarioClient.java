package pe.edu.cibertec.serviceorder.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.cibertec.serviceorder.config.FeignClientConfig;
import pe.edu.cibertec.serviceorder.dto.UsuarioResponseDTO;

@FeignClient(
        name = "security",
        url = "http://auth-service2:8087/users",
        configuration = FeignClientConfig.class
)
public interface UsuarioClient {
    @GetMapping("/findById/{id}")
    UsuarioResponseDTO findById(@PathVariable Long id);
}
