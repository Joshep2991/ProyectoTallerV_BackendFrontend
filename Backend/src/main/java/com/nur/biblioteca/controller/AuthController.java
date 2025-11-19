package com.nur.biblioteca.controller;

import com.nur.biblioteca.model.UserAccount;
import com.nur.biblioteca.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    // vista de login (si usas front estatico, podes servir la pagina frontend en /frontend)
    @GetMapping("/login")
    public String loginPage(@RequestParam(value="error", required=false) String error, Model model){
        if(error != null) model.addAttribute("error", error);
        return "login"; // si usas thymeleaf, crea templates/login.html
    }

    // registro via formulario (form post)
    @PostMapping("/register")
    public ResponseEntity<?> registrar(@ModelAttribute UserAccount datos) {
        try {
            userService.registrarUsuario(datos);
            return ResponseEntity.ok().body("registrado_ok");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body("error_servidor");
        }
    }

    // endpoint simple para comprobar sesion actual
    @GetMapping("/whoami")
    @ResponseBody
    public ResponseEntity<?> whoami(HttpServletRequest req){
        var principal = req.getUserPrincipal();
        if(principal == null) return ResponseEntity.ok().body("anonimo");
        return ResponseEntity.ok().body(principal.getName());
    }
}
