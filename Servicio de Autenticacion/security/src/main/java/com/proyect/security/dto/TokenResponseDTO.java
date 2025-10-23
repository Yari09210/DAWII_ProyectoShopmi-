package com.proyect.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TokenResponseDTO {

    private String accessToken;
    private String refreshToken;
    private UsuarioResponseDTO usuario;
}
