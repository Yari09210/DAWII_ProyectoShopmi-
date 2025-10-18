package com.proyect.security.security;

import com.proyect.security.model.User;
import com.proyect.security.repository.UserRepository;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User u = userRepository.findByCorreo(email).orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));

        String roleName = (u.getRole() != null && u.getRole().getName() != null)
                ? u.getRole().getName().trim().toUpperCase()
                : "USER";

        // Asegura el prefijo ROLE_
        if (!roleName.startsWith("ROLE_")) {
            roleName = "ROLE_" + roleName;
        }

        var auths = AuthorityUtils.createAuthorityList(roleName);

        return new org.springframework.security.core.userdetails.User(
                u.getCorreo(),
                u.getPassword(),
                u.isEnabled(),
                true,
                true,
                true,
                auths
        );
    }
}