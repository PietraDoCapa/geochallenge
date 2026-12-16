package com.geochallenge.geochallenge.controller;

import com.geochallenge.geochallenge.Entity.Resposta;
import com.geochallenge.geochallenge.service.RespostaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/respostas")
public class RespostaController {

    private final RespostaService respostaService;

    public RespostaController(RespostaService respostaService) {
        this.respostaService = respostaService;
    }

    @PostMapping
    public ResponseEntity<Resposta> cadastrar(@RequestBody Resposta resposta) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(respostaService.cadastrarResposta(resposta));
    }

    @GetMapping
    public ResponseEntity<List<Resposta>> listar() {
        return ResponseEntity.ok(respostaService.listarRespostas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resposta> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(respostaService.buscarRespostaPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resposta> atualizar(
            @PathVariable Long id,
            @RequestBody Resposta resposta) {
        return ResponseEntity.ok(
                respostaService.atualizarResposta(id, resposta));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        respostaService.excluirResposta(id);
        return ResponseEntity.noContent().build();
    }
}

