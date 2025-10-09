package pe.edu.cibertec.servicecatalog.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/imagenes/categorias/**", "/imagenes/marcas/**")
                .addResourceLocations("file:C:/imagenes/categorias/", "file:C:/imagenes/marcas/");
    }
}
