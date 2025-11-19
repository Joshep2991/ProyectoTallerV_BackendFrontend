package com.nur.biblioteca.repository;

import com.nur.biblioteca.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}
