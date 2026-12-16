package com.geochallenge.geochallenge.service;

import com.geochallenge.geochallenge.Entity.Pergunta;
import com.geochallenge.geochallenge.repository.PerguntaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerguntaService {

    private final PerguntaRepository perguntaRepository;

    public PerguntaService(PerguntaRepository perguntaRepository) {
        this.perguntaRepository = perguntaRepository;
    }

    public Pergunta cadastrarPergunta(Pergunta pergunta) {
        return perguntaRepository.save(pergunta);
    }

    public List<Pergunta> listarPerguntas() {
        return perguntaRepository.findAll();
    }

    public Pergunta buscarPerguntaPorId(Long id) {
        return perguntaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pergunta não encontrada!"));
    }

    public Pergunta atualizarPergunta(Long id, Pergunta perguntaAtualizada) {
        Pergunta pergunta = buscarPerguntaPorId(id);

        pergunta.setEnunciado(perguntaAtualizada.getEnunciado());
        pergunta.setImagemUrl(perguntaAtualizada.getImagemUrl());
        pergunta.setRespostaPais(perguntaAtualizada.getRespostaPais());
        pergunta.setDificuldade(perguntaAtualizada.getDificuldade());
        pergunta.setCategoria(perguntaAtualizada.getCategoria());

        return perguntaRepository.save(pergunta);
    }

    public void excluirPergunta(Long id) {
        Pergunta pergunta = buscarPerguntaPorId(id);
        perguntaRepository.delete(pergunta);
    }
}