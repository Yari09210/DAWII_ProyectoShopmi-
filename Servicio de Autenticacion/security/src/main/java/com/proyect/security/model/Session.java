package com.proyect.security.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "sessions")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long userId;

    @Column(nullable=false, unique = true)
    private String sessionId; // UUID

    private String userAgent;
    private String ip;

    @Column(nullable=false)
    private Instant createdAt;

    private Instant revokedAt;

    @Builder.Default
    private Boolean revoked = false;
}
