package pe.edu.cibertec.serviceorder.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Configuration
public class FeignClientConfig {

    @Bean
    public RequestInterceptor feignRequestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                // 1) Intentar obtener token desde SecurityContext (credenciales almacenadas allí)
                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
                if (authentication != null) {
                    Object creds = authentication.getCredentials();
                    if (creds instanceof String token && StringUtils.hasText(token)) {
                        template.header(HttpHeaders.AUTHORIZATION, "Bearer " + token);
                        return;
                    }
                }

                // 2) Fallback: copiar header Authorization del HttpServletRequest actual
                var attrs = RequestContextHolder.getRequestAttributes();
                if (attrs instanceof ServletRequestAttributes sra) {
                    HttpServletRequest request = sra.getRequest();
                    String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
                    if (StringUtils.hasText(authHeader)) {
                        template.header(HttpHeaders.AUTHORIZATION, authHeader);
                        return;
                    }
                }
            }
        };
    }
}

