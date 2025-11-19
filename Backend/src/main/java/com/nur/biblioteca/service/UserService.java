package com.nur.biblioteca.service;

import com.nur.biblioteca.dto.AuthRequest;
import com.nur.biblioteca.model.UserAccount;
import com.nur.biblioteca.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserAccount register(UserAccount user) {
        if (userRepository.existsByCorreo(user.getCorreo())) {
            throw new RuntimeException("El correo ya está registrado");
        }
        return userRepository.save(user);
    }

    public UserAccount login(AuthRequest request) {
        return userRepository.findByCorreo(request.getCorreo())
                .filter(u -> u.getContrasena().equals(request.getContrasena()))
                .orElseThrow(() -> new RuntimeException("Correo o contraseña incorrectos"));
    }
}
