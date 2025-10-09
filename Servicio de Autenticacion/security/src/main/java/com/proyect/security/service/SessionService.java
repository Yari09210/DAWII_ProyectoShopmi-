package com.proyect.security.service;

import com.proyect.security.model.Session;
import com.proyect.security.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepository;

    public Session save(Session session){
        return sessionRepository.save(session);
    }

    public Optional<Session> findBySessionIdAndRevokedFalse(String sessionId){
        return sessionRepository.findBySessionIdAndRevokedFalse(sessionId);
    }
}
