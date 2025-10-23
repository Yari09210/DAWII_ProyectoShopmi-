package com.proyect.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RefreshResponseDTO {
    private String accessToken;
    private String refreshToken;
}
