package com.nur.biblioteca.controller;

import com.nur.biblioteca.model.Libro;
import com.nur.biblioteca.model.Ejemplar;
import com.nur.biblioteca.service.CatalogoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class CatalogoController {
    private final CatalogoService catalogoService;

    public CatalogoController(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    // listar y buscar
    @GetMapping
    public List<Libro> listar(@RequestParam(required = false) String q) {
        return catalogoService.buscarPorTitulo(q);
    }

    // detalle libro + ejemplares
    @GetMapping("/{id}")
    public Optional<Libro> detalle(@PathVariable Long id) {
        return catalogoService.findLibro(id);
    }

    @GetMapping("/{id}/ejemplares")
    public List<Ejemplar> ejemplares(@PathVariable Long id) {
        return catalogoService.listarEjemplares(id);
    }
}
