package com.geochallenge.geochallenge.service;

import com.geochallenge.geochallenge.Entity.Resposta;
import com.geochallenge.geochallenge.repository.RespostaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RespostaService {

    private final RespostaRepository respostaRepository;

    public RespostaService(RespostaRepository respostaRepository) {
        this.respostaRepository = respostaRepository;
    }

    public Resposta cadastrarResposta(Resposta resposta) {
        return respostaRepository.save(resposta);
    }

    public List<Resposta> listarRespostas() {
        return respostaRepository.findAll();
    }

    public Resposta buscarRespostaPorId(Long id) {
        return respostaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resposta não encontrada!"));
    }

    public Resposta atualizarResposta(Long id, Resposta respostaAtualizada) {
        Resposta resposta = buscarRespostaPorId(id);

        resposta.setRespostaDigitada(respostaAtualizada.getRespostaDigitada());
        resposta.setAcertou(respostaAtualizada.getAcertou());
        resposta.setPulou(respostaAtualizada.getPulou());
        resposta.setPontosPerdidos(respostaAtualizada.getPontosPerdidos());
        resposta.setPartida(respostaAtualizada.getPartida());
        resposta.setPergunta(respostaAtualizada.getPergunta());

        return respostaRepository.save(resposta);
    }

    public void excluirResposta(Long id) {
        Resposta resposta = buscarRespostaPorId(id);
        respostaRepository.delete(resposta);
    }
}