package com.geochallenge.geochallenge.controller;

import com.geochallenge.geochallenge.Entity.Pais;
import com.geochallenge.geochallenge.service.PaisService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paises")
public class PaisController {

    private final PaisService paisService;

    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @PostMapping
    public ResponseEntity<Pais> cadastrar(@RequestBody Pais pais) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paisService.cadastrarPais(pais));
    }

    @PostMapping("/lote")
    public ResponseEntity<List<Pais>> cadastrarVarios(@RequestBody List<Pais> paises) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paisService.cadastrarVarios(paises));
    }

    @GetMapping
    public ResponseEntity<List<Pais>> listar() {
        return ResponseEntity.ok(paisService.listarPaises());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pais> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(paisService.buscarPaisPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        paisService.excluirPais(id);
        return ResponseEntity.noContent().build();
    }
}