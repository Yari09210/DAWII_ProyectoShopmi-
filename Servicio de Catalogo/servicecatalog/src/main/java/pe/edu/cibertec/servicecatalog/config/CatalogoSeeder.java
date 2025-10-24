package pe.edu.cibertec.servicecatalog.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.edu.cibertec.servicecatalog.entity.Categoria;
import pe.edu.cibertec.servicecatalog.entity.Marca;
import pe.edu.cibertec.servicecatalog.repository.CategoriaRepository;
import pe.edu.cibertec.servicecatalog.repository.MarcaRepository;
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
                            .build(),
                    Categoria.builder()
                            .img("computo.jpg")
                            .nombre("Laptops y Equipos de Cómputo")
                            .estado(true)
                            .build(),
                    Categoria.builder()
                            .img("audio.jpg")
                            .nombre("Audio y Accesorios Bluetooth")
                            .estado(true)
                            .build(),
                    Categoria.builder()
                            .img("gaming.jpg")
                            .nombre("Gaming y Consolas")
                            .estado(true)
                            .build(),
                    Categoria.builder()
                            .img("hogar-inteligente.jpg")
                            .nombre("Hogar Inteligente y Domótica")
                            .estado(true)
                            .build(),
                    Categoria.builder()
                            .img("fotografia.jpg")
                            .nombre("Cámaras y Fotografía Digital")
                            .estado(true)
                            .build()
            );

            categorias.forEach(cat ->
                    categoriaRepository.findByNomCategoria(cat.getNombre())
                            .orElseGet(() -> categoriaRepository.save(cat))
            );

            // Marcas iniciales
            List<Marca> marcas = List.of(
                    Marca.builder().img("apple.jpg").nombre("Apple").estado(true).build(),
                    Marca.builder().img("samsung.jpg").nombre("Samsung").estado(true).build(),
                    Marca.builder().img("xiaomi.jpg").nombre("Xiaomi").estado(true).build(),
                    Marca.builder().img("sony.jpg").nombre("Sony").estado(true).build(),
                    Marca.builder().img("hp.jpg").nombre("HP").estado(true).build(),
                    Marca.builder().img("lenovo.jpg").nombre("Lenovo").estado(true).build(),
                    Marca.builder().img("dji.jpg").nombre("DJI").estado(true).build(),
                    Marca.builder().img("gopro.jpg").nombre("GoPro").estado(true).build(),
                    Marca.builder().img("anker.jpg").nombre("Anker").estado(true).build(),
                    Marca.builder().img("tp-link.jpg").nombre("TP-Link").estado(true).build()
            );

            marcas.forEach(m ->
                    marcaRepository.findByNombreMarca(m.getNombre())
                            .orElseGet(() -> marcaRepository.save(m))
            );

            System.out.println("✅ Seed de categorías y marcas creado correctamente");
        };
    }

}
