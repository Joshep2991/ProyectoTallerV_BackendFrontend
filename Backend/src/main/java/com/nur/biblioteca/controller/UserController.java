package com.nur.biblioteca.controller;

import com.nur.biblioteca.dto.AuthRequest;
import com.nur.biblioteca.model.UserAccount;
import com.nur.biblioteca.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/registro")
    public UserAccount registrar(@RequestBody UserAccount user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public UserAccount login(@RequestBody AuthRequest request) {
        return userService.login(request);
    }
}
