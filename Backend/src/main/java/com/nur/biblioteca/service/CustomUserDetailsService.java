package com.nur.biblioteca.service;

import com.nur.biblioteca.model.UserAccount;
import com.nur.biblioteca.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository repo;

    public CustomUserDetailsService(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        UserAccount u = repo.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("usuario_no_encontrado"));
        List<SimpleGrantedAuthority> roles = List.of(new SimpleGrantedAuthority("ROLE_" + u.getRol()));
        return new User(u.getCorreo(), u.getContrasena(), roles);
    }
}
