package com.proyect.security.service;

import com.proyect.security.model.User;
import com.proyect.security.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public UserService(UserRepository userRepository, PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public Optional<User> findById(Long id){
        return userRepository.findById(id);
    }

    public Optional<User> findByEmail(String email){
        return userRepository.findByCorreo(email);
    }

    public Optional<User> findByDocumentNumber(String documentNumber){
        return userRepository.findByNumeroDocumento(documentNumber);
    }

    public User save(User user){
        //Encriptar contraseña
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User enable(Long id, boolean enabled){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));
        user.setEnabled(enabled);
        return userRepository.save(user);
    }
}
