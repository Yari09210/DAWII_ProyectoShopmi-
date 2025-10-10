package com.proyect.security.controller;

import com.proyect.security.mapper.UserMapper;
import com.proyect.security.model.AppUser;
import com.proyect.security.service.RoleService;
import com.proyect.security.service.AppUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.commondto.dto.UsuarioResponseDTO;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private AppUserService appUserService;
    @Autowired
    private RoleService roleService;

    @GetMapping("/findById/{id}")
    public ResponseEntity<List<UsuarioResponseDTO>> findById(@PathVariable Long id){
        List<UsuarioResponseDTO> usersList = appUserService.findAll().stream()
                                                            .map(UserMapper::convertToDTO).toList();
        return ResponseEntity.ok(usersList);
    }

    @GetMapping("/findAll")
    public ResponseEntity<UsuarioResponseDTO> findAll(@PathVariable Long id){
        return appUserService.findById(id)
                .map(UserMapper::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Habilitar / Deshabilitar usuario
    @PatchMapping("/enable/{id}")
    public ResponseEntity<UsuarioResponseDTO> enable(@PathVariable Long id, @RequestParam boolean enabled) {
        AppUser updatedAppUser = appUserService.enable(id, enabled);
        return ResponseEntity.ok(UserMapper.convertToDTO(updatedAppUser));
    }

}
