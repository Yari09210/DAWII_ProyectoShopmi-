package com.proyect.security.repository;

import com.proyect.security.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCorreo(String correo);
    Optional<User> findByNumeroDocumento(String numeroDocumento);
    Optional<User> findByTelefono(String telefono);
}
