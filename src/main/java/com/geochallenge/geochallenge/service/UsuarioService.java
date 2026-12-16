package com.geochallenge.geochallenge.service;

import com.geochallenge.geochallenge.Entity.Usuario;
import com.geochallenge.geochallenge.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UsuarioService {

    private JwtService jwtService;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService ) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    public Usuario buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
    }


    public void verificarEmailDisponivel(String email) {
        if (usuarioRepository.existsByEmail(email)) {
            throw new RuntimeException("Este e-mail já está cadastrado!");
        }
    }
    public Usuario cadastrarUsuario(Usuario usuario) {

        verificarEmailDisponivel(usuario.getEmail());

        validarSenha(usuario.getSenha());

        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        usuario.setPerfil("JOGADOR");
        return usuarioRepository.save(usuario);
    }
    public void desativarConta(String email) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        usuario.setAtivo(false);

        usuarioRepository.save(usuario);
    }

    private void validarSenha(String senha) {

        if (senha == null || senha.length() < 8) {
            throw new RuntimeException("A senha deve ter no mínimo 8 caracteres.");
        }

        if (!senha.matches(".*[A-Z].*")) {
            throw new RuntimeException("A senha deve conter uma letra maiúscula.");
        }

        if (!senha.matches(".*[a-z].*")) {
            throw new RuntimeException("A senha deve conter uma letra minúscula.");
        }

        if (!senha.matches(".*[0-9].*")) {
            throw new RuntimeException("A senha deve conter um número.");
        }

        if (!senha.matches(".*[^a-zA-Z0-9].*")) {
            throw new RuntimeException("A senha deve conter um caractere especial.");
        }
    }
    public String login(String email, String senha) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos."));

        if (!Boolean.TRUE.equals(usuario.getAtivo())) {
            throw new RuntimeException("Esta conta está desativada.");
        }

        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            throw new RuntimeException("E-mail ou senha inválidos.");
        }

        return jwtService.gerarToken(usuario.getEmail());
    }

}
