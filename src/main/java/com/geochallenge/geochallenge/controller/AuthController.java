package com.geochallenge.geochallenge.controller;

import com.geochallenge.geochallenge.Entity.Usuario;
import com.geochallenge.geochallenge.dto.LoginDTO;
import com.geochallenge.geochallenge.dto.UsuarioDTO;
import com.geochallenge.geochallenge.service.UsuarioService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastrar(@RequestBody UsuarioDTO dto) {

        Usuario usuario = Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .senha(dto.getSenha())
                .build();

        Usuario usuarioSalvo = usuarioService.cadastrarUsuario(usuario);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensagem", "Usuário cadastrado com sucesso!"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {

        String token = usuarioService.login(
                dto.getEmail(),
                dto.getSenha()
        );

        return ResponseEntity.ok(Map.of("token", token));
    }
}
