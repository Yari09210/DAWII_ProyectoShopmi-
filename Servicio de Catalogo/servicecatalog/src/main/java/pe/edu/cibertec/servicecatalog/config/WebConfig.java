package pe.edu.cibertec.servicecatalog.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${file.upload-dir.categorias}")
    private String uploadDirCat;

    @Value("${file.upload-dir.marcas}")
    private String uploadDirMar;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String rutaCat = Paths.get(uploadDirCat).toAbsolutePath().toUri().toString();
        String rutaMar = Paths.get(uploadDirMar).toAbsolutePath().toUri().toString();

        registry.addResourceHandler("/imagenes/categorias/**")
                .addResourceLocations(rutaCat);

        registry.addResourceHandler("/imagenes/marcas/**")
                .addResourceLocations(rutaMar);
    }
}
