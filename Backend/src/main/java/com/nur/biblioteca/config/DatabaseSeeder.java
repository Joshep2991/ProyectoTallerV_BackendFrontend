package com.nur.biblioteca.config;

import com.nur.biblioteca.model.UserAccount;
import com.nur.biblioteca.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DatabaseSeeder {

    @Bean
    public CommandLineRunner seed(UserRepository userRepository, BCryptPasswordEncoder encoder) {
        return args -> {

            String adminEmail = "admin@localhost";

            // Evitar crear duplicados
            if (!userRepository.existsByCorreo(adminEmail)) {

                UserAccount admin = new UserAccount();
                admin.setNombre("Administrador General");
                admin.setCorreo(adminEmail);
                admin.setContrasena(encoder.encode("root")); // contraseña: root
                admin.setRol("ADMIN");
                admin.setMatricula("000000");

                userRepository.save(admin);

                System.out.println(">>> ADMIN CREADO: admin@localhost / root");
            } else {
                System.out.println(">>> ADMIN YA EXISTE, NO SE CREO OTRO");
            }
        };
    }
}
