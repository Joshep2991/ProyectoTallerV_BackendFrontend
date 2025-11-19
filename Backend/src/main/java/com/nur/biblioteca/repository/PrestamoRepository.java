package com.nur.biblioteca.repository;

import com.nur.biblioteca.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByUsuarioIdAndEstado(Long usuarioId, String estado);
    List<Prestamo> findByUsuarioId(Long usuarioId);
}
