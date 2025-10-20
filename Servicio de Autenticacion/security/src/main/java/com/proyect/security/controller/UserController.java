package com.proyect.security.controller;

import com.proyect.security.mapper.UserMapper;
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

    @GetMapping("/findAll")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UsuarioResponseDTO>> findAll(){
        List<UsuarioResponseDTO> usersList = userService.findAll().stream()
                                                            .map(UserMapper::convertToDTO).toList();
        return ResponseEntity.ok(usersList);
    }

    @GetMapping("/findById/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'VENDEDOR')")
    public ResponseEntity<UsuarioResponseDTO> findById(@PathVariable Long id){
        return userService.findById(id)
                .map(UserMapper::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
