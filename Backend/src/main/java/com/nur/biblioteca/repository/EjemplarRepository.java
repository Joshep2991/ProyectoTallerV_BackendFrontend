package com.nur.biblioteca.repository;

import com.nur.biblioteca.model.Ejemplar;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EjemplarRepository extends JpaRepository<Ejemplar, Long> {
    List<Ejemplar> findByLibroId(Long libroId);
    List<Ejemplar> findByLibroIdAndEstado(Long libroId, String estado);
}
