package com.nur.biblioteca.controller;

import com.nur.biblioteca.service.PrestamoService;
import com.nur.biblioteca.model.Prestamo;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "*")
public class PrestamoController {
    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    // solicitar prestamo (body: usuarioId, ejemplarId)
    @PostMapping("/solicitar")
    public String solicitar(@RequestBody SolicitudPrestamo req) {
        return prestamoService.solicitarPrestamo(req.getUsuarioId(), req.getEjemplarId());
    }

    // prestamos por usuario
    @GetMapping("/usuario/{userId}")
    public List<Prestamo> porUsuario(@PathVariable Long userId) {
        return prestamoService.prestamosPorUsuario(userId);
    }

    // DTO interno
    public static class SolicitudPrestamo {
        private Long usuarioId;
        private Long ejemplarId;
        public Long getUsuarioId() { return usuarioId; }
        public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
        public Long getEjemplarId() { return ejemplarId; }
        public void setEjemplarId(Long ejemplarId) { this.ejemplarId = ejemplarId; }
    }
}
