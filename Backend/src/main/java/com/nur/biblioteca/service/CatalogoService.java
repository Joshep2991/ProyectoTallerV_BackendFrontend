package com.nur.biblioteca.service;

import com.nur.biblioteca.model.Libro;
import com.nur.biblioteca.model.Ejemplar;
import com.nur.biblioteca.repository.LibroRepository;
import com.nur.biblioteca.repository.EjemplarRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CatalogoService {
    private final LibroRepository libroRepo;
    private final EjemplarRepository ejemplarRepo;

    public CatalogoService(LibroRepository libroRepo, EjemplarRepository ejemplarRepo) {
        this.libroRepo = libroRepo;
        this.ejemplarRepo = ejemplarRepo;
    }

    public List<Libro> buscarPorTitulo(String q) {
        if (q == null || q.isBlank()) return libroRepo.findAll();
        return libroRepo.findByTituloContainingIgnoreCase(q);
    }

    public Optional<Libro> findLibro(Long id) {
        return libroRepo.findById(id);
    }

    public List<Ejemplar> listarEjemplares(Long libroId) {
        return ejemplarRepo.findByLibroId(libroId);
    }
}
