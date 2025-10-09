package com.proyect.security.repository;

import com.proyect.security.model.Session;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface SessionRepository extends CrudRepository<Session, Long> {
    Optional<Session> findBySessionIdAndRevokedFalse(String sessionId);
}
