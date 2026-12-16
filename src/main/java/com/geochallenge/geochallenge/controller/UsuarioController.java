package com.geochallenge.geochallenge.controller;

import com.geochallenge.geochallenge.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @DeleteMapping("/minha-conta")
    public ResponseEntity<Void> desativarMinhaConta(Authentication authentication) {

        String email = authentication.getName();

        usuarioService.desativarConta(email);

        return ResponseEntity.noContent().build();
    }
}
