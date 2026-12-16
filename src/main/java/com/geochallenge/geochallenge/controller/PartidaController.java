package com.geochallenge.geochallenge.controller;

import com.geochallenge.geochallenge.Entity.Partida;
import com.geochallenge.geochallenge.dto.PartidaJogoDTO;
import com.geochallenge.geochallenge.service.PartidaService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/partidas")
public class PartidaController {

    private final PartidaService partidaService;

    public PartidaController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    private PartidaJogoDTO converterParaDTO(Partida partida) {
        PartidaJogoDTO dto = new PartidaJogoDTO();

        dto.setId(partida.getId());
        dto.setDataInicio(partida.getDataInicio());
        dto.setCategoriaId(partida.getCategoria().getId());

        return dto;
    }

    @PostMapping("/iniciar")
    public ResponseEntity<PartidaJogoDTO> iniciar(
            @RequestParam Long categoriaId,
            Principal principal) {

        Partida partida = partidaService.iniciarPartida(
                categoriaId,
                principal.getName()
        );

        return ResponseEntity.status(201)
                .body(converterParaDTO(partida));
    }

    @GetMapping
    public ResponseEntity<List<PartidaJogoDTO>> listar(Principal principal) {

        List<PartidaJogoDTO> partidas = partidaService
                .listarPartidas(principal.getName())
                .stream()
                .map(this::converterParaDTO)
                .toList();

        return ResponseEntity.ok(partidas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartidaJogoDTO> buscar(
            @PathVariable Long id,
            Principal principal) {

        Partida partida = partidaService.buscarPartidaPorId(
                id,
                principal.getName()
        );

        return ResponseEntity.ok(converterParaDTO(partida));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id,
            Principal principal) {

        partidaService.excluirPartida(id, principal.getName());

        return ResponseEntity.noContent().build();
    }
}
