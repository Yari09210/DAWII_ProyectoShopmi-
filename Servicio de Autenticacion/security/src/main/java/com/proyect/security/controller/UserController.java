package com.proyect.security.controller;

import com.proyect.security.mapper.UserMapper;
import com.proyect.security.model.User;
import com.proyect.security.service.RoleService;
import com.proyect.security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.commondto.dto.UsuarioResponseDTO;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private RoleService roleService;

    @GetMapping("/findById/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<List<UsuarioResponseDTO>> findById(@PathVariable Long id){
        List<UsuarioResponseDTO> usersList = userService.findAll().stream()
                                                            .map(UserMapper::convertToDTO).toList();
        return ResponseEntity.ok(usersList);
    }

    @GetMapping("/findAll")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<UsuarioResponseDTO> findAll(@PathVariable Long id){
        return userService.findById(id)
                .map(UserMapper::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Habilitar / Deshabilitar usuario
    @PatchMapping("/enable/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<UsuarioResponseDTO> enable(@PathVariable Long id, @RequestParam boolean enabled) {
        User updatedUser = userService.enable(id, enabled);
        return ResponseEntity.ok(UserMapper.convertToDTO(updatedUser));
    }

}
