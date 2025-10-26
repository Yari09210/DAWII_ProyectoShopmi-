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
                    Producto.builder().nomproducto("Samsung Galaxy A35").imgproducto("smartphones9.jpg")
                            .descripcion("Smartphone con pantalla Super AMOLED de 6.6, cámara de 50 MP y procesador Exynos 1380")
                            .preuni(1299.99).stock(100).estproducto(true).codmarca(2).codcategoria(1).build(),
                    Producto.builder().nomproducto("Samsung Galaxy S20").imgproducto("smartphones10.jpg")
                            .descripcion("Smartphone de gama alta con pantalla AMOLED de 6.2, cámara triple de 64 MP y grabación en 8K")
                            .preuni(1999.99).stock(80).estproducto(true).codmarca(2).codcategoria(1).build(),
                    Producto.builder().nomproducto("Funda Antigolpes para iPhone 15 Pro Max").imgproducto("smartphones11.jpg")
                            .descripcion("Funda resistente a golpes, elegante y ligera, ideal para proteger tu iPhone 15 Pro Max")
                            .preuni(29.99).stock(200).estproducto(true).codmarca(1).codcategoria(1).build(),
                    Producto.builder().nomproducto("Cargador Rápido Samsung 25W USB-C").imgproducto("smartphones12.jpg")
                            .descripcion("Cargador rápido original de 25W, ideal para todos los dispositivos Samsung")
                            .preuni(24.99).stock(150).estproducto(true).codmarca(2).codcategoria(1).build(),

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
                    Producto.builder().nomproducto("Xiaomi RedmiBook Pro 15").imgproducto("computo4.jpg")
                            .descripcion("Laptop con pantalla 2.5K y procesador Ryzen 7.")
                            .preuni(899.99).stock(12).estproducto(true).codmarca(3).codcategoria(2).build(),

                    Producto.builder().nomproducto("Sony VAIO SX14").imgproducto("computo5.jpg")
                            .descripcion("Laptop premium con diseño ligero y pantalla 4K.")
                            .preuni(1499.99).stock(5).estproducto(true).codmarca(4).codcategoria(2).build(),

                    Producto.builder().nomproducto("HP Pavilion x360").imgproducto("computo6.jpg")
                            .descripcion("Laptop convertible con pantalla táctil y rendimiento versátil.")
                            .preuni(799.99).stock(20).estproducto(true).codmarca(5).codcategoria(2).build(),

                    Producto.builder().nomproducto("HP Victus Gaming").imgproducto("computo7.jpg")
                            .descripcion("Laptop gamer con tarjeta gráfica dedicada y buen enfriamiento.")
                            .preuni(999.99).stock(9).estproducto(true).codmarca(5).codcategoria(2).build(),

                    Producto.builder().nomproducto("Lenovo IdeaPad 3").imgproducto("computo8.jpg")
                            .descripcion("Laptop confiable para uso diario con excelente batería.")
                            .preuni(649.99).stock(25).estproducto(true).codmarca(6).codcategoria(2).build(),

                    Producto.builder().nomproducto("Lenovo Legion 5 Pro").imgproducto("computo9.jpg")
                            .descripcion("Laptop para gaming con pantalla de alta tasa de refresco.")
                            .preuni(1299.99).stock(6).estproducto(true).codmarca(6).codcategoria(2).build(),

                    Producto.builder().nomproducto("Anker Docking Station").imgproducto("computo10.jpg")
                            .descripcion("Estación de acoplamiento USB-C para laptops.")
                            .preuni(149.99).stock(18).estproducto(true).codmarca(9).codcategoria(2).build(),

                    Producto.builder().nomproducto("TP-Link Adaptador USB WiFi 6").imgproducto("computo11.jpg")
                            .descripcion("Mejora tu conexión con este adaptador WiFi rápido.")
                            .preuni(39.99).stock(30).estproducto(true).codmarca(10).codcategoria(2).build(),

                    Producto.builder().nomproducto("DJI Wireless Mouse").imgproducto("computo12.jpg")
                            .descripcion("Mouse inalámbrico con diseño ergonómico y precisión láser.")
                            .preuni(59.99).stock(14).estproducto(true).codmarca(7).codcategoria(2).build(),
                    // AUDIO
                    Producto.builder().nomproducto("Bose QuietComfort 45").imgproducto("audio1.jpg")
                            .descripcion("Auriculares inalámbricos con cancelación de ruido superior.")
                            .preuni(329.99).stock(25).estproducto(true).codmarca(11).codcategoria(3).build(),
                    Producto.builder().nomproducto("Sony WH-1000XM5").imgproducto("audio2.jpg")
                            .descripcion("Auriculares premium con cancelación de ruido y sonido de alta resolución.")
                            .preuni(399.99).stock(20).estproducto(true).codmarca(4).codcategoria(3).build(),
                    Producto.builder().nomproducto("Xiaomi Redmi Buds 4").imgproducto("audio3.jpg")
                            .descripcion("Auriculares Bluetooth con buena autonomía y calidad.")
                            .preuni(39.99).stock(30).estproducto(true).codmarca(3).codcategoria(3).build(),

                    Producto.builder().nomproducto("Sony WH-1000XM5").imgproducto("audio4.jpg")
                            .descripcion("Audífonos over-ear con cancelación de ruido líder en el mercado.")
                            .preuni(349.99).stock(10).estproducto(true).codmarca(4).codcategoria(3).build(),

                    Producto.builder().nomproducto("HP Bluetooth Headset 400").imgproducto("audio5.jpg")
                            .descripcion("Auriculares ligeros para uso diario y llamadas.")
                            .preuni(59.99).stock(25).estproducto(true).codmarca(5).codcategoria(3).build(),

                    Producto.builder().nomproducto("Lenovo LP40 Pro").imgproducto("audio6.jpg")
                            .descripcion("Auriculares Bluetooth compactos con sonido envolvente.")
                            .preuni(29.99).stock(40).estproducto(true).codmarca(6).codcategoria(3).build(),

                    Producto.builder().nomproducto("Anker Soundcore Life Q30").imgproducto("audio7.jpg")
                            .descripcion("Auriculares con cancelación activa y batería de 40h.")
                            .preuni(89.99).stock(22).estproducto(true).codmarca(9).codcategoria(3).build(),

                    Producto.builder().nomproducto("Anker Soundcore Liberty Air 2").imgproducto("audio8.jpg")
                            .descripcion("Auriculares con micrófono dual y carga inalámbrica.")
                            .preuni(99.99).stock(18).estproducto(true).codmarca(9).codcategoria(3).build(),

                    Producto.builder().nomproducto("GoPro Pro 3.5mm Mic Adapter").imgproducto("audio9.jpg")
                            .descripcion("Adaptador de audio para cámaras GoPro.")
                            .preuni(49.99).stock(12).estproducto(true).codmarca(8).codcategoria(3).build(),

                    Producto.builder().nomproducto("TP-Link UB500").imgproducto("audio10.jpg")
                            .descripcion("Adaptador Bluetooth USB para conectar audio inalámbrico.")
                            .preuni(19.99).stock(35).estproducto(true).codmarca(10).codcategoria(3).build(),

                    Producto.builder().nomproducto("DJI Mic").imgproducto("audio11.jpg")
                            .descripcion("Micrófono inalámbrico profesional ideal para grabación de video.")
                            .preuni(329.99).stock(8).estproducto(true).codmarca(7).codcategoria(3).build(),

                    Producto.builder().nomproducto("Sony SRS-XB13").imgproducto("audio12.jpg")
                            .descripcion("Mini parlante Bluetooth con Extra Bass y resistencia al agua.")
                            .preuni(59.99).stock(17).estproducto(true).codmarca(4).codcategoria(3).build(),
                    // GAMING
                    Producto.builder().nomproducto("PlayStation 5").imgproducto("gaming1.jpg")
                            .descripcion("Consola de nueva generación con gráficos 4K y SSD ultra rápido.")
                            .preuni(499.99).stock(15).estproducto(true).codmarca(12).codcategoria(4).build(),
                    Producto.builder().nomproducto("Xbox Series X").imgproducto("gaming2.jpg")
                            .descripcion("Consola de última generación con retrocompatibilidad y potencia de 12 TFLOPs.")
                            .preuni(499.99).stock(10).estproducto(true).codmarca(13).codcategoria(4).build(),
                    Producto.builder().codcategoria(4).imgproducto("gaming3.jpg")
                            .nomproducto("Nintendo Switch OLED")
                            .descripcion("Consola híbrida portátil con pantalla OLED y juegos exclusivos.")
                            .preuni(349.99).codmarca(1).stock(20).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming4.jpg")
                            .nomproducto("Mouse Gaming Logitech G502 HERO")
                            .descripcion("Mouse ergonómico con sensor de alta precisión.")
                            .preuni(59.99).codmarca(5).stock(25).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming5.jpg")
                            .nomproducto("HP OMEN 16")
                            .descripcion("Laptop gamer con GPU dedicada y pantalla de alta frecuencia.")
                            .preuni(1299.99).codmarca(5).stock(8).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming6.jpg")
                            .nomproducto("Lenovo Legion Go")
                            .descripcion("Consola portátil con sistema Windows para gaming completo.")
                            .preuni(699.99).codmarca(6).stock(7).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming7.jpg")
                            .nomproducto("Mando Xbox Wireless")
                            .descripcion("Control inalámbrico con agarre mejorado y compatibilidad amplia.")
                            .preuni(59.99).codmarca(5).stock(30).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming8.jpg")
                            .nomproducto("Anker Cargador Doble para Controles")
                            .descripcion("Base de carga rápida para mandos de consola.")
                            .preuni(39.99).codmarca(9).stock(15).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming9.jpg")
                            .nomproducto("DJI GamePad Pro")
                            .descripcion("Controlador ergonómico para juegos móviles y drones.")
                            .preuni(89.99).codmarca(7).stock(5).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming10.jpg")
                            .nomproducto("GoPro MAX")
                            .descripcion("Cámara 360 ideal para grabaciones inmersivas en VR y gaming.")
                            .preuni(499.99).codmarca(8).stock(6).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming11.jpg")
                            .nomproducto("TP-Link Archer GX90")
                            .descripcion("Router gaming con triple banda y optimización de latencia.")
                            .preuni(229.99).codmarca(10).stock(10).estproducto(true).build(),

                    Producto.builder().codcategoria(4).imgproducto("gaming12.jpg")
                            .nomproducto("Sony INZONE H9")
                            .descripcion("Auriculares gaming con cancelación de ruido y audio espacial.")
                            .preuni(279.99).codmarca(4).stock(9).estproducto(true).build(),
                    // HOGAR
                    Producto.builder().nomproducto("Robot Aspirador Roomba i7").imgproducto("hogar1.jpg")
                            .descripcion("Robot aspirador inteligente con mapeo de habitaciones y limpieza automática.")
                            .preuni(599.99).stock(8).estproducto(true).codmarca(14).codcategoria(5).build(),
                    Producto.builder().nomproducto("Purificador de Aire Xiaomi Mi Air Purifier 4").imgproducto("hogar2.jpg")
                            .descripcion("Purificador con filtros HEPA y control inteligente por app.")
                            .preuni(129.99).stock(12).estproducto(true).codmarca(3).codcategoria(5).build(),
                    Producto.builder().codcategoria(5).imgproducto("hogar3.jpg")
                            .nomproducto("Xiaomi Sensor de Temperatura y Humedad")
                            .descripcion("Sensor inteligente para monitoreo ambiental.")
                            .preuni(19.99).codmarca(3).stock(25).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar4.jpg")
                            .nomproducto("Sony Bravia XR OLED")
                            .descripcion("Smart TV con inteligencia cognitiva y control por voz.")
                            .preuni(1799.99).codmarca(4).stock(5).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar5.jpg")
                            .nomproducto("HP Smart Tank 7305")
                            .descripcion("Impresora inalámbrica con control vía app.")
                            .preuni(289.99).codmarca(5).stock(8).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar6.jpg")
                            .nomproducto("Lenovo Smart Clock 2")
                            .descripcion("Reloj inteligente con pantalla táctil y Google Assistant.")
                            .preuni(69.99).codmarca(6).stock(12).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar7.jpg")
                            .nomproducto("DJI Mini 2 SE")
                            .descripcion("Drone compacto con retorno automático y conexión a casa.")
                            .preuni(399.99).codmarca(7).stock(6).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar8.jpg")
                            .nomproducto("GoPro Hero como cámara de seguridad")
                            .descripcion("Cámara versátil para vigilancia doméstica.")
                            .preuni(299.99).codmarca(8).stock(10).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar9.jpg")
                            .nomproducto("Anker Eufy Video Doorbell")
                            .descripcion("Timbre inteligente con cámara y reconocimiento facial.")
                            .preuni(179.99).codmarca(9).stock(9).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar10.jpg")
                            .nomproducto("TP-Link Tapo C200")
                            .descripcion("Cámara de seguridad Wi-Fi con visión nocturna.")
                            .preuni(39.99).codmarca(10).stock(18).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar11.jpg")
                            .nomproducto("TP-Link Tapo P100")
                            .descripcion("Enchufe inteligente controlable desde el móvil.")
                            .preuni(24.99).codmarca(10).stock(30).estproducto(true).build(),

                    Producto.builder().codcategoria(5).imgproducto("hogar12.jpg")
                            .nomproducto("Anker Eufy Smart Bulb")
                            .descripcion("Foco inteligente con control por voz y app.")
                            .preuni(29.99).codmarca(9).stock(20).estproducto(true).build(),

                    // FOTOGRAFÍA
                    Producto.builder().nomproducto("Canon EOS R6").imgproducto("fotografia1.jpg")
                            .descripcion("Cámara mirrorless full-frame con estabilización de 5 ejes y 20 FPS.")
                            .preuni(2499.99).stock(5).estproducto(true).codmarca(15).codcategoria(6).build(),

                    Producto.builder().nomproducto("Nikon Z6 II").imgproducto("fotografia2.jpg")
                            .descripcion("Cámara mirrorless full-frame con doble ranura para tarjetas y 14 FPS.")
                            .preuni(1999.99).stock(6).estproducto(true).codmarca(16).codcategoria(6).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia3.jpg")
                            .nomproducto("DJI Osmo Pocket 2")
                            .descripcion("Cámara portátil con estabilizador y calidad 4K.")
                            .preuni(349.99).codmarca(7).stock(10).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia4.jpg")
                            .nomproducto("HP Sprocket")
                            .descripcion("Mini impresora fotográfica para móviles con conexión Bluetooth.")
                            .preuni(129.99).codmarca(5).stock(15).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia5.jpg")
                            .nomproducto("Anker Ring Light 10")
                            .descripcion("Aro de luz LED con soporte para selfies y grabaciones.")
                            .preuni(49.99).codmarca(9).stock(25).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia6.jpg")
                            .nomproducto("Lenovo 500 FHD Webcam")
                            .descripcion("Cámara web Full HD para videollamadas y grabaciones.")
                            .preuni(59.99).codmarca(6).stock(20).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia7.jpg")
                            .nomproducto("TP-Link Tapo C325WB")
                            .descripcion("Cámara exterior con ultra visión y tecnología ColorPro.")
                            .preuni(109.99).codmarca(10).stock(8).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia8.jpg")
                            .nomproducto("Samsung Galaxy Camera 2")
                            .descripcion("Cámara compacta con Android y conectividad Wi-Fi.")
                            .preuni(299.99).codmarca(2).stock(9).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia9.jpg")
                            .nomproducto("iPhone 15 Pro - Modo Cinemático")
                            .descripcion("Smartphone con cámara triple y grabación en ProRes.")
                            .preuni(1199.99).codmarca(1).stock(14).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia10.jpg")
                            .nomproducto("Sony ZV-E10")
                            .descripcion("Cámara ideal para vlogging con pantalla abatible y micrófono externo.")
                            .preuni(749.99).codmarca(4).stock(7).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia11.jpg")
                            .nomproducto("DJI Mavic Air 2")
                            .descripcion("Drone con cámara 4K y modos inteligentes de fotografía.")
                            .preuni(799.99).codmarca(7).stock(5).estproducto(true).build(),

                    Producto.builder().codcategoria(6).imgproducto("fotografia12.jpg")
                            .nomproducto("Xiaomi Mi 360° Home Camera 2K")
                            .descripcion("Cámara de vigilancia con visión nocturna y control desde app.")
                            .preuni(54.99).codmarca(3).stock(18).estproducto(true).build()
            );

            for (Producto p : productos) {
                productoRepository.findByNomproductoIgnoreCase(p.getNomproducto())
                        .orElseGet(() -> productoRepository.save(p));
            }

            System.out.println("✅ Seed de productos completo creado correctamente");
        };
    }
}