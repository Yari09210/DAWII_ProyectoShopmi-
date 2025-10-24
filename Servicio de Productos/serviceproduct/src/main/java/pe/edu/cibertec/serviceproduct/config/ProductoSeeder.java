package pe.edu.cibertec.serviceproduct.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.edu.cibertec.serviceproduct.model.Producto;
import pe.edu.cibertec.serviceproduct.repository.ProductoRepository;

import java.util.List;

@Configuration
public class ProductoSeeder {

    @Bean
    CommandLineRunner seedProductos(ProductoRepository productoRepository) {
        return args -> {

            List<Producto> productos = List.of(
                    // SMARTPHONES
                    Producto.builder().nomproducto("iPhone 15 Pro Max 128GB").imgproducto("smartphones1.jpg")
                            .descripcion("Smartphone de última generación con cámara de 48 MP y rendimiento excepcional")
                            .preuni(1299.99).stock(50).estproducto(true).codmarca(1).codcategoria(1).build(),
                    Producto.builder().nomproducto("Samsung Galaxy S24 Ultra 256GB").imgproducto("smartphones2.jpg")
                            .descripcion("Pantalla Dynamic AMOLED 2X, 5G, cámara de 200 MP y diseño premium")
                            .preuni(1499.99).stock(40).estproducto(true).codmarca(2).codcategoria(1).build(),
                    Producto.builder().nomproducto("Xiaomi Redmi Note 13 Pro+ 5G").imgproducto("smartphones3.jpg")
                            .descripcion("Smartphone 5G con procesador potente, pantalla de 120Hz y cámara de 200 MP")
                            .preuni(499.99).stock(60).estproducto(true).codmarca(3).codcategoria(1).build(),
                    Producto.builder().nomproducto("Sony Xperia 1 IV").imgproducto("smartphones4.jpg")
                            .descripcion("Smartphone con pantalla 4K OLED y cámara avanzada para video y fotografía")
                            .preuni(1299.99).stock(30).estproducto(true).codmarca(4).codcategoria(1).build(),
                    Producto.builder().nomproducto("HP Calc Pro X45").imgproducto("smartphones5.jpg")
                            .descripcion("Smartphone de alto rendimiento con funciones avanzadas de cálculo")
                            .preuni(799.99).stock(25).estproducto(true).codmarca(5).codcategoria(1).build(),
                    Producto.builder().nomproducto("Lenovo Legion Phone Duel 2").imgproducto("smartphones6.jpg")
                            .descripcion("Smartphone gamer con dual cooling y pantalla de 144Hz")
                            .preuni(999.99).stock(35).estproducto(true).codmarca(6).codcategoria(1).build(),
                    Producto.builder().nomproducto("Samsung Galaxy A55").imgproducto("smartphones7.jpg")
                            .descripcion("Smartphone de gama media con pantalla Super AMOLED de 6.6 cámara triple de 50 MP y batería de 5000 mAh")
                            .preuni(1699.99).stock(45).estproducto(true).codmarca(2).codcategoria(1).build(),
                    Producto.builder().nomproducto("Anker PowerCore 20000 mAh").imgproducto("smartphones8.jpg")
                            .descripcion("Power bank de alta capacidad con carga rápida para smartphones")
                            .preuni(49.99).stock(120).estproducto(true).codmarca(9).codcategoria(1).build(),

                    // COMPUTO
                    Producto.builder().nomproducto("MacBook Air M2").imgproducto("computo1.jpg")
                            .descripcion("Laptop ligera con chip Apple M2, ideal para productividad.")
                            .preuni(1199.99).stock(15).estproducto(true).codmarca(1).codcategoria(2).build(),
                    Producto.builder().nomproducto("MacBook Pro 14").imgproducto("computo2.jpg")
                            .descripcion("Potente laptop para profesionales con chip M3 y pantalla Liquid Retina.")
                            .preuni(1999.99).stock(10).estproducto(true).codmarca(1).codcategoria(2).build(),
                    Producto.builder().nomproducto("Samsung Galaxy Book3").imgproducto("computo3.jpg")
                            .descripcion("Laptop ultradelgada con pantalla AMOLED y gran rendimiento.")
                            .preuni(1099.99).stock(8).estproducto(true).codmarca(2).codcategoria(2).build(),

                    // AUDIO
                    Producto.builder().nomproducto("Bose QuietComfort 45").imgproducto("audio1.jpg")
                            .descripcion("Auriculares inalámbricos con cancelación de ruido superior.")
                            .preuni(329.99).stock(25).estproducto(true).codmarca(11).codcategoria(3).build(),
                    Producto.builder().nomproducto("Sony WH-1000XM5").imgproducto("audio2.jpg")
                            .descripcion("Auriculares premium con cancelación de ruido y sonido de alta resolución.")
                            .preuni(399.99).stock(20).estproducto(true).codmarca(4).codcategoria(3).build(),

                    // GAMING
                    Producto.builder().nomproducto("PlayStation 5").imgproducto("gaming1.jpg")
                            .descripcion("Consola de nueva generación con gráficos 4K y SSD ultra rápido.")
                            .preuni(499.99).stock(15).estproducto(true).codmarca(12).codcategoria(4).build(),
                    Producto.builder().nomproducto("Xbox Series X").imgproducto("gaming2.jpg")
                            .descripcion("Consola de última generación con retrocompatibilidad y potencia de 12 TFLOPs.")
                            .preuni(499.99).stock(10).estproducto(true).codmarca(13).codcategoria(4).build(),

                    // HOGAR
                    Producto.builder().nomproducto("Robot Aspirador Roomba i7").imgproducto("hogar1.jpg")
                            .descripcion("Robot aspirador inteligente con mapeo de habitaciones y limpieza automática.")
                            .preuni(599.99).stock(8).estproducto(true).codmarca(14).codcategoria(5).build(),
                    Producto.builder().nomproducto("Purificador de Aire Xiaomi Mi Air Purifier 4").imgproducto("hogar2.jpg")
                            .descripcion("Purificador con filtros HEPA y control inteligente por app.")
                            .preuni(129.99).stock(12).estproducto(true).codmarca(3).codcategoria(5).build(),

                    // FOTOGRAFÍA
                    Producto.builder().nomproducto("Canon EOS R6").imgproducto("fotografia1.jpg")
                            .descripcion("Cámara mirrorless full-frame con estabilización de 5 ejes y 20 FPS.")
                            .preuni(2499.99).stock(5).estproducto(true).codmarca(15).codcategoria(6).build(),
                    Producto.builder().nomproducto("Nikon Z6 II").imgproducto("fotografia2.jpg")
                            .descripcion("Cámara mirrorless full-frame con doble ranura para tarjetas y 14 FPS.")
                            .preuni(1999.99).stock(6).estproducto(true).codmarca(16).codcategoria(6).build()
            );

            for (Producto p : productos) {
                productoRepository.findByNomProductoIgnoreCase(p.getNomproducto())
                        .orElseGet(() -> productoRepository.save(p));
            }

            System.out.println("✅ Seed de productos completo creado correctamente");
        };
    }
}