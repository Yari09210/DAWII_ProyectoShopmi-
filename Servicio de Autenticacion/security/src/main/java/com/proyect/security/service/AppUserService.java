package com.proyect.security.service;

import com.proyect.security.model.AppUser;
import com.proyect.security.repository.AppUserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppUserService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder encoder;

    public AppUserService(AppUserRepository appUserRepository, PasswordEncoder encoder) {
        this.appUserRepository = appUserRepository;
        this.encoder = encoder;
    }

    public List<AppUser> findAll(){
        return appUserRepository.findAll();
    }

    public Optional<AppUser> findById(Long id){
        return appUserRepository.findById(id);
    }

    public Optional<AppUser> findByEmail(String email){
        return appUserRepository.findByEmail(email);
    }

    public Optional<AppUser> findByDocumentNumber(String documentNumber){
        return appUserRepository.findByDocumentNumber(documentNumber);
    }

    public AppUser save(AppUser appUser){
        //Encriptar contraseña
        appUser.setPassword(encoder.encode(appUser.getPassword()));
        return appUserRepository.save(appUser);
    }

    public AppUser enable(Long id, boolean enabled){
        AppUser appUser = appUserRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));
        appUser.setEnabled(enabled);
        return appUserRepository.save(appUser);
    }
}
