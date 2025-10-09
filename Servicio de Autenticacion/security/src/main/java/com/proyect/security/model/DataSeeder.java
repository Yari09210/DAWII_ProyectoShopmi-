package com.proyect.security.model;

import com.proyect.security.repository.RoleRepository;
import com.proyect.security.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    private final RoleRepository rr;
    private final AppUserRepository ur;
    private final PasswordEncoder enc;

    public DataSeeder(RoleRepository rr, AppUserRepository ur, PasswordEncoder enc) {
        this.rr = rr;
        this.ur = ur;
        this.enc = enc;
    }

    @Bean
    CommandLineRunner seed(RoleRepository rr, AppUserRepository ur, PasswordEncoder enc) {
        return args -> {
            var adminRole = rr.findByName("ROLE_ADMIN").orElseGet(() -> rr.save(Role.builder().name("ROLE_ADMIN").build()));
            var clienteRole = rr.findByName("ROLE_CLIENTE").orElseGet(() -> rr.save(Role.builder().name("ROLE_CLIENTE").build()));
            var vendedorRole = rr.findByName("ROLE_VENDEDOR").orElseGet(() -> rr.save(Role.builder().name("ROLE_VENDEDOR").build()));

            ur.findByEmail("admin@gmail.com").orElseGet(() ->
                    ur.save(AppUser.builder().email("admin@gmail.com")
                                          .password(enc.encode("12345678"))
                                          .firstname("Admin")
                                          .lastname("Demo")
                                          .createdAt(LocalDateTime.now())
                                          .role(adminRole)
                                          .enabled(true).build())
            );

            ur.findByEmail("cliente@gmail.com").orElseGet(() ->
                    ur.save(AppUser.builder().email("cliente@gmail.com")
                                          .password(enc.encode("12345678"))
                                          .firstname("Cliente")
                                          .lastname("Demo")
                                          .createdAt(LocalDateTime.now())
                                          .role(clienteRole)
                                          .enabled(true).build())
            );

            ur.findByEmail("vendedor@gmail.com").orElseGet(() ->
                    ur.save(AppUser.builder().email("vendedor@gmail.com")
                                          .password(enc.encode("12345678"))
                                          .firstname("Vendedor")
                                          .lastname("Demo")
                                          .createdAt(LocalDateTime.now())
                                          .role(vendedorRole)
                                          .enabled(true).build())
            );
        };
    }
}
