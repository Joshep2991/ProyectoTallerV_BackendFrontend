package com.nur.biblioteca.service;

import com.nur.biblioteca.model.*;
import com.nur.biblioteca.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PrestamoService {
    private final PrestamoRepository prestamoRepo;
    private final EjemplarRepository ejemplarRepo;
    private final UserRepository userRepo;

    private final int DIAS_PRESTAMO = 14; // valor por defecto; puedes leer desde config en la BD

    public PrestamoService(PrestamoRepository prestamoRepo, EjemplarRepository ejemplarRepo, UserRepository userRepo) {
        this.prestamoRepo = prestamoRepo;
        this.ejemplarRepo = ejemplarRepo;
        this.userRepo = userRepo;
    }

    @Transactional
    public String solicitarPrestamo(Long usuarioId, Long ejemplarId) {
        Optional<UserAccount> uOpt = userRepo.findById(usuarioId);
        if (uOpt.isEmpty()) return "usuario_no_encontrado";
        Optional<Ejemplar> eOpt = ejemplarRepo.findById(ejemplarId);
        if (eOpt.isEmpty()) return "ejemplar_no_encontrado";
        Ejemplar ej = eOpt.get();
        if (!"disponible".equalsIgnoreCase(ej.getEstado())) return "no_disponible";

        Prestamo p = new Prestamo();
        p.setUsuario(uOpt.get());
        p.setEjemplar(ej);
        p.setEstado("activo");
        p.setFechaDevolucionEstimada(LocalDateTime.now().plusDays(DIAS_PRESTAMO));
        prestamoRepo.save(p);

        ej.setEstado("prestado");
        ejemplarRepo.save(ej);

        return "ok";
    }

    public List<Prestamo> prestamosPorUsuario(Long usuarioId) {
        return prestamoRepo.findByUsuarioId(usuarioId);
    }
}
