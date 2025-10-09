package com.proyect.security.controller;

import com.proyect.security.mapper.UserMapper;
import com.proyect.security.model.AppUser;
import com.proyect.security.model.RefreshToken;
import com.proyect.security.model.Role;
import com.proyect.security.model.Session;
import com.proyect.security.repository.RefreshTokenRepository;
import com.proyect.security.repository.RoleRepository;
import com.proyect.security.repository.SessionRepository;
import com.proyect.security.repository.AppUserRepository;
import com.proyect.security.security.JwtService;
import com.proyect.security.service.RefreshTokenService;
import com.proyect.security.service.RoleService;
import com.proyect.security.service.SessionService;
import com.proyect.security.service.AppUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.commondto.dto.RefreshRequestDTO;
import pe.edu.cibertec.commondto.dto.TokenResponseDTO;
import pe.edu.cibertec.commondto.dto.UsuarioLoginDTO;
import pe.edu.cibertec.commondto.dto.UsuarioRequestDTO;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshRepo;
    private final long refreshTtlDays;
    private final AppUserRepository userRepo;
    private final PasswordEncoder encoder;
    private final SessionRepository sessionRepo;
    private final RoleRepository roleRepo;

    @Autowired
    private AppUserService appUserService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private SessionService sessionService;
    @Autowired
    private RefreshTokenService refreshTokenService;

    public AuthController(AuthenticationManager am, JwtService js, AppUserRepository ur, PasswordEncoder enc,
                          SessionRepository sr, RefreshTokenRepository rr,
                          @Value("${app.jwt.refresh-ttl-days}") long refreshTtlDays, RoleRepository roler) {

        this.authManager = am;
        this.jwtService = js;
        this.userRepo = ur;
        this.encoder = enc;
        this.sessionRepo = sr;
        this.refreshRepo = rr;
        this.refreshTtlDays = refreshTtlDays;
        this.roleRepo = roler;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> create(@RequestBody UsuarioRequestDTO usuario) {
        Role defaultRole = roleService.findByName("ROLE_CLIENTE")
                .orElseGet(() -> roleService.save(Role.builder().name("ROLE_CLIENTE").build()));

        if (appUserService.findByEmail(usuario.getCorreo()).isPresent()) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("mensaje", "Correo no válido"));
        }

        if (appUserService.findByDocumentNumber(usuario.getNumeroDocumento()).isPresent()) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("mensaje", "DNI no válido"));
        }
        appUserService.save(UserMapper.convertToEntity(usuario, defaultRole));
        return ResponseEntity.ok(Map.of("mensaje", "Usuario registrado correctamente"));
    }

    //record LoginRequest(String username, String password){}
    //record TokenResponse(String accessToken, String refreshToken, UsuarioResponseDTO usuario){}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioLoginDTO req,
                                                  @RequestHeader(value = "User-Agent", required = false) String ua,
                                                  @RequestHeader(value = "X-Forwarded-For", required = false) String ip) {

        try {
            // Validación de usuario y contraseña
            authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getCorreo(), req.getContrasenia()));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body(Map.of("error", "Credenciales inválidas"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", "Error interno en autenticación"));
        }

        AppUser user = appUserService.findByEmail(req.getCorreo()).orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + req.getCorreo()));
        //Construir y crear sesión
        var session = Session.builder()
                             .userId(user.getId())
                             .sessionId(UUID.randomUUID().toString())
                             .userAgent(ua)
                             .ip(ip)
                             .createdAt(Instant.now())
                             .revoked(false)
                             .build();
        sessionService.save(session);
        //Generar token
        var access = jwtService.generateAccessToken(user.getEmail(), session.getSessionId(), user.getRole().getName());
        //Generar token de refresco
        var refresh = RefreshToken.builder()
                                  .token(UUID.randomUUID().toString() + UUID.randomUUID())
                                  .userId(user.getId())
                                  .sessionId(session.getSessionId())
                                  .expiresAt(Instant.now().plus(refreshTtlDays, ChronoUnit.DAYS))
                                  .revoked(false)
                                  .build();
        refreshTokenService.save(refresh);
        return ResponseEntity.ok(new TokenResponseDTO(access, refresh.getToken(), UserMapper.convertToDTO(user)));
    }

    //record RefreshRequest(String refreshToken){}

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponseDTO> refresh(@RequestBody RefreshRequestDTO refreshRequest){
        var stored = refreshTokenService.findByTokenAndRevokedFalse(refreshRequest.getRefreshToken())
                .orElseThrow(() -> new RuntimeException("Refresh token inválido"));
        if (stored.getExpiresAt().isBefore(Instant.now())) {
            throw new RuntimeException("Refresh token expirado");
        }
        var session = sessionService.findBySessionIdAndRevokedFalse(stored.getSessionId())
                .orElseThrow(() -> new RuntimeException("Sesión expirada"));
        var user = appUserService.findById(stored.getUserId()).orElseThrow();
        var access = jwtService.generateAccessToken(user.getEmail(), session.getSessionId(), user.getRole().getName());
        return ResponseEntity.ok(new TokenResponseDTO(access, refreshRequest.getRefreshToken(), UserMapper.convertToDTO(user)));
    }

    //record LogoutRequest(String refreshToken){}

    @PostMapping("/logout")
    public ResponseEntity<Map<String,String>> logout(@RequestBody RefreshRequestDTO refreshRequest){
        // Revoca refresh y sesión asociada
        refreshTokenService.findByTokenAndRevokedFalse(refreshRequest.getRefreshToken()).ifPresent(rt -> {
            rt.setRevoked(true); rt.setRevokedAt(Instant.now());
            refreshTokenService.save(rt);
            sessionService.findBySessionIdAndRevokedFalse(rt.getSessionId()).ifPresent(s -> { s.setRevoked(true); s.setRevokedAt(Instant.now()); sessionService.save(s); });
        });
        return ResponseEntity.ok(Map.of("estado","ok"));
    }
}

