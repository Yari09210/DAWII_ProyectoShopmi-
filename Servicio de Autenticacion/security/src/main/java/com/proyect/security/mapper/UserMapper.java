package com.proyect.security.mapper;

import com.proyect.security.model.AppUser;
import com.proyect.security.model.Role;
import pe.edu.cibertec.commondto.dto.UsuarioRequestDTO;
import pe.edu.cibertec.commondto.dto.UsuarioResponseDTO;

public class UserMapper {

    public static UsuarioResponseDTO convertToDTO(AppUser appUser) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(appUser.getId());
        dto.setNumeroDocumento(appUser.getDocumentNumber());
        dto.setNombre(appUser.getFirstname());
        dto.setApellido(appUser.getLastname());
        dto.setFechaNacimiento(appUser.getBirthDate());
        dto.setSexo(appUser.getSex());
        dto.setTelefono(appUser.getPhoneNumber());
        dto.setNomRol(appUser.getRole() != null ? appUser.getRole().getName() : null);
        return dto;
    }

    public static AppUser convertToEntity(UsuarioRequestDTO usuarioRequestDTO, Role defaultRole) {
        AppUser appUser = new AppUser();
        appUser.setDocumentNumber(usuarioRequestDTO.getNumeroDocumento());
        appUser.setFirstname(usuarioRequestDTO.getNombre());
        appUser.setLastname(usuarioRequestDTO.getApellido());
        appUser.setBirthDate(usuarioRequestDTO.getFechaNacimiento());
        appUser.setSex(usuarioRequestDTO.getSexo());
        appUser.setPhoneNumber(usuarioRequestDTO.getTelefono());
        appUser.setEmail(usuarioRequestDTO.getCorreo());
        appUser.setPassword(usuarioRequestDTO.getContrasenia());
        appUser.setRole(defaultRole);
        return appUser;
    }
}
