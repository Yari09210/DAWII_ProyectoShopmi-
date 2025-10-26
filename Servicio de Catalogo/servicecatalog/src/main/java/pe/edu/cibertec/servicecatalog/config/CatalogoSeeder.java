package pe.edu.cibertec.servicecatalog.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.edu.cibertec.servicecatalog.entity.Categoria;
import pe.edu.cibertec.servicecatalog.entity.Marca;
import pe.edu.cibertec.servicecatalog.repository.CategoriaRepository;
import pe.edu.cibertec.servicecatalog.repository.MarcaRepository;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class CatalogoSeeder {

    @Bean
    CommandLineRunner seedCatalogo(CategoriaRepository categoriaRepository, MarcaRepository marcaRepository) {
        return args -> {

            // Categorías iniciales
            List<Categoria> categorias = List.of(
                    Categoria.builder()
                            .img("smartphones.jpg")
                            .nombre("Smartphones y Accesorios")
                            .estado(true)
                            .creado(LocalDateTime.now())
                            .actualizado(LocalDateTime.now())
                            .build(),
                    Categoria.builder()
                            .img("computo.jpg")
                            .nombre("Laptops y Equipos de Cómputo")
                            .estado(true)
                            .creado(LocalDateTime.now())
                            .actualizado(LocalDateTime.now())
                            .build(),
                    Categoria.builder()
                            .img("audio.jpg")
                            .nombre("Audio y Accesorios Bluetooth")
                            .estado(true)
                            .creado(LocalDateTime.now())
                            .actualizado(LocalDateTime.now())
                            .build(),
                    Categoria.builder()
                            .img("gaming.jpg")
                            .nombre("Gaming y Consolas")
                            .estado(true)
                            .creado(LocalDateTime.now())
                            .actualizado(LocalDateTime.now())
                            .build(),
                    Categoria.builder()
                            .img("hogar-inteligente.jpg")
                            .nombre("Hogar Inteligente y Domótica")
                            .estado(true)
                            .creado(LocalDateTime.now())
                            .actualizado(LocalDateTime.now())
                            .build(),
                    Categoria.builder()
                            .img("fotografia.jpg")
                            .nombre("Cámaras y Fotografía Digital")
                            .estado(true)
                            .creado(LocalDateTime.now())
                            .actualizado(LocalDateTime.now())
                            .build()
            );

            categorias.forEach(cat ->
                    categoriaRepository.findByNombre(cat.getNombre())
                            .orElseGet(() -> categoriaRepository.save(cat))
            );

            // Marcas iniciales
            List<Marca> marcas = List.of(
                    Marca.builder().img("apple.jpg").nombre("Apple").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("samsung.jpg").nombre("Samsung").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("xiaomi.jpg").nombre("Xiaomi").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("sony.jpg").nombre("Sony").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("hp.jpg").nombre("HP").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("lenovo.jpg").nombre("Lenovo").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("dji.jpg").nombre("DJI").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("gopro.jpg").nombre("GoPro").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("anker.jpg").nombre("Anker").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build(),
                    Marca.builder().img("tp-link.jpg").nombre("TP-Link").estado(true).creado(LocalDateTime.now()).actualizado(LocalDateTime.now()).build()
            );

            marcas.forEach(m ->
                    marcaRepository.findByNombre(m.getNombre())
                            .orElseGet(() -> marcaRepository.save(m))
            );

            System.out.println("✅ Seed de categorías y marcas creado correctamente");
        };
    }

}
