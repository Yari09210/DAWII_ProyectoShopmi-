package com.proyect.security.service;

import com.proyect.security.mapper.UserMapper;
import com.proyect.security.model.User;
import com.proyect.security.repository.RoleRepository;
import com.proyect.security.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.commondto.dto.UsuarioRequestDTO;
import pe.edu.cibertec.commondto.dto.UsuarioResponseDTO;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder encoder;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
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

    public UsuarioResponseDTO save(UsuarioRequestDTO usuarioRequestDTO, String roleName){
        userRepository.findByCorreo(usuarioRequestDTO.getCorreo())
                .ifPresent(user -> {
                    throw new IllegalArgumentException("Correo ya registrado");
                });
        userRepository.findByNumeroDocumento(usuarioRequestDTO.getNumeroDocumento())
                .ifPresent(user -> {
                    throw new IllegalArgumentException("DNI ya registrado");
                });

        var role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("No existe el role " + roleName));

        var user = UserMapper.toEntity(usuarioRequestDTO, role, encoder);
        return UserMapper.toDto(userRepository.save(user));
    }

    public User enable(Long id, boolean enabled){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));
        user.setEnabled(enabled);
        return userRepository.save(user);
    }
}
