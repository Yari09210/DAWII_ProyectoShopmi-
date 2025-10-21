package com.proyect.security.mapper;

import com.proyect.security.model.User;
import com.proyect.security.model.Role;
import org.springframework.security.crypto.password.PasswordEncoder;
import pe.edu.cibertec.commondto.dto.UsuarioRequestDTO;
import pe.edu.cibertec.commondto.dto.UsuarioResponseDTO;

public class UserMapper {

    public static UsuarioResponseDTO toDto(User user) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(user.getId());
        dto.setNumeroDocumento(user.getNumeroDocumento());
        dto.setNombre(user.getNombre());
        dto.setApellido(user.getApellido());
        dto.setFechaNacimiento(user.getFechaNacimiento());
        dto.setSexo(user.getSexo());
        dto.setTelefono(user.getTelefono());
        dto.setRolId(user.getRole() != null ? user.getRole().getId() : null);
        return dto;
    }

    public static User toEntity(UsuarioRequestDTO usuarioRequestDTO, Role defaultRole, PasswordEncoder passwordEncoder) {
        User user = new User();
        user.setNumeroDocumento(usuarioRequestDTO.getNumeroDocumento());
        user.setNombre(usuarioRequestDTO.getNombre());
        user.setApellido(usuarioRequestDTO.getApellido());
        user.setFechaNacimiento(usuarioRequestDTO.getFechaNacimiento());
        user.setSexo(usuarioRequestDTO.getSexo());
        user.setTelefono(usuarioRequestDTO.getTelefono());
        user.setCorreo(usuarioRequestDTO.getCorreo());
        user.setPassword(passwordEncoder.encode(usuarioRequestDTO.getContrasenia()));
        user.setRole(defaultRole);
        return user;
    }
}
