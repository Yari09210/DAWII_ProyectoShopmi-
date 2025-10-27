package pe.edu.cibertec.serviceorder.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.edu.cibertec.serviceorder.model.EstadoPedido;
import pe.edu.cibertec.serviceorder.repository.EstadoPedidoRepository;

@Configuration
public class EstadoPedidoSeeder {

    @Bean
    CommandLineRunner seedEstadoPedido(EstadoPedidoRepository estadoPedidoRepository) {
        return args -> {

            String[] estados = {
                    "Pendiente",
                    "Pagado",
                    "Preparado",
                    "Procesado",
                    "Cancelado",
                    "Entregado"
            };

            for (String nomEstado : estados) {
                estadoPedidoRepository.findByNomEstadoIgnoreCase(nomEstado)
                        .orElseGet(() -> estadoPedidoRepository.save(
                                EstadoPedido.builder()
                                        .nomEstado(nomEstado)
                                        .build()
                        ));
            }

            System.out.println("✅ Seed de estados de pedido creado correctamente");
        };
    }
}
