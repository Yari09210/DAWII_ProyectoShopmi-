package com.proyect.security.service;

import com.proyect.security.model.RefreshToken;
import com.proyect.security.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    public RefreshToken save(RefreshToken refreshToken){
        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByTokenAndRevokedFalse(String token){
        return refreshTokenRepository.findByTokenAndRevokedFalse(token);
    }
}
