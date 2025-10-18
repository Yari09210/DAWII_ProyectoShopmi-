package com.proyect.security.config;

import com.proyect.security.model.User;
import com.proyect.security.model.Role;
import com.proyect.security.repository.RoleRepository;
import com.proyect.security.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    private final RoleRepository rr;
    private final UserRepository ur;
    private final PasswordEncoder enc;

    public DataSeeder(RoleRepository rr, UserRepository ur, PasswordEncoder enc) {
        this.rr = rr;
        this.ur = ur;
        this.enc = enc;
    }

    @Bean
    CommandLineRunner seed(RoleRepository rr, UserRepository ur, PasswordEncoder enc) {
        return args -> {
            // 1) Roles
            var adminRole = rr.findByName("ADMIN")
                    .orElseGet(() -> rr.save(Role.builder().name("ADMIN").build()));
            var clienteRole = rr.findByName("CLIENTE")
                    .orElseGet(() -> rr.save(Role.builder().name("CLIENTE").build()));
            var vendedorRole = rr.findByName("VENDEDOR")
                    .orElseGet(() -> rr.save(Role.builder().name("VENDEDOR").build()));

            // 2) Usuarios (todos sus campos NOT NULL + role)
            ur.findByCorreo("admin@example.com").orElseGet(() ->
                    ur.save(User.builder()
                            .password(enc.encode("12345678"))
                            .enabled(true) // ver nota @Builder.Default abajo
                            .role(adminRole)
                            .numeroDocumento("00000001")
                            .apellido("Admin")
                            .nombre("Super")
                            .fechaNacimiento(LocalDate.of(1990, 1, 1))
                            .sexo('M')
                            .telefono("999999999")
                            .correo("admin@example.com")
                            .fechaCreacion(LocalDateTime.now()) // ver nota @Builder.Default
                            .build())
            );

            ur.findByCorreo("cliente@example.com").orElseGet(() ->
                    ur.save(User.builder()
                            .password(enc.encode("12345678"))
                            .enabled(true)
                            .role(clienteRole)
                            .numeroDocumento("00000002")
                            .apellido("Cliente")
                            .nombre("Demo")
                            .fechaNacimiento(LocalDate.of(1995, 5, 5))
                            .sexo('F')
                            .telefono("988888888")
                            .correo("cliente@example.com")
                            .fechaCreacion(LocalDateTime.now())
                            .build())
            );

            ur.findByCorreo("vendedor@example.com").orElseGet(() ->
                    ur.save(User.builder()
                            .password(enc.encode("12345678"))
                            .enabled(true)
                            .role(vendedorRole)
                            .numeroDocumento("00000003")
                            .apellido("Vendedor")
                            .nombre("Demo")
                            .fechaNacimiento(LocalDate.of(1992, 3, 3))
                            .sexo('M')
                            .telefono("977777777")
                            .correo("vendedor@example.com")
                            .fechaCreacion(LocalDateTime.now())
                            .build())
            );

            System.out.println("Seed de roles y usuarios creado ✅");
        };
    }
}
