package com.geochallenge.geochallenge.controller;

import com.geochallenge.geochallenge.Entity.Pergunta;
import com.geochallenge.geochallenge.service.PerguntaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perguntas")
public class PerguntaController {

    private final PerguntaService perguntaService;

    public PerguntaController(PerguntaService perguntaService) {
        this.perguntaService = perguntaService;
    }

    @PostMapping
    public ResponseEntity<Pergunta> cadastrar(
            @RequestBody Pergunta pergunta) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(perguntaService.cadastrarPergunta(pergunta));
    }

    @GetMapping
    public ResponseEntity<List<Pergunta>> listar() {
        return ResponseEntity.ok(perguntaService.listarPerguntas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pergunta> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(
                perguntaService.buscarPerguntaPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pergunta> atualizar(
            @PathVariable Long id,
            @RequestBody Pergunta pergunta) {
        return ResponseEntity.ok(
                perguntaService.atualizarPergunta(id, pergunta));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        perguntaService.excluirPergunta(id);
        return ResponseEntity.noContent().build();
    }
}


