
package com.geochallenge.geochallenge.service;

import com.geochallenge.geochallenge.Entity.*;
import com.geochallenge.geochallenge.dto.PerguntaJogoDTO;
import com.geochallenge.geochallenge.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.Duration;
import java.text.Normalizer;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PartidaService {

    private final PartidaRepository partidaRepository;
    private final UsuarioRepository usuarioRepository;
    private final CategoriaRepository categoriaRepository;
    private final PaisRepository paisRepository;
    private final PerguntaRepository perguntaRepository;
    private final RespostaRepository respostaRepository;

    public PartidaService(
            PartidaRepository partidaRepository,
            UsuarioRepository usuarioRepository,
            CategoriaRepository categoriaRepository,
            PaisRepository paisRepository,
            PerguntaRepository perguntaRepository,
            RespostaRepository respostaRepository) {

        this.partidaRepository = partidaRepository;
        this.usuarioRepository = usuarioRepository;
        this.categoriaRepository = categoriaRepository;
        this.paisRepository = paisRepository;
        this.perguntaRepository = perguntaRepository;
        this.respostaRepository = respostaRepository;
    }

    // Iniciar partida
    public Partida iniciarPartida(Long categoriaId, String email) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada."));

        verificarModalidade(categoria.getNome());

        Partida partida = new Partida();

        partida.setDataInicio(LocalDateTime.now());
        partida.setUsuario(usuario);
        partida.setCategoria(categoria);
        partida.setPontuacaoAtual(1000);
        partida.setFinalizada(false);

        return partidaRepository.save(partida);
    }

    // Gerar próxima pergunta
    @Transactional
    public PerguntaJogoDTO gerarPergunta(Long partidaId, String email) {

        Partida partida = buscarPartidaPorId(partidaId, email);

        if (partida.getFinalizada()) {
            throw new RuntimeException("Esta partida já foi finalizada.");
        }

        if (respostaRepository.countByPartidaId(partidaId) >= 10) {
            throw new RuntimeException("As 10 perguntas já foram respondidas.");
        }

        List<String> paisesUsados = respostaRepository
                .findByPartidaId(partidaId)
                .stream()
                .map(r -> r.getPergunta().getRespostaPais())
                .collect(Collectors.toList());

        List<Pais> paisesDisponiveis = paisRepository.findAll()
                .stream()
                .filter(p -> p.getNome() != null)
                .filter(p -> p.getBandeiraPais() != null)
                .filter(p -> !p.getBandeiraPais().isBlank())
                .filter(p -> !paisesUsados.contains(p.getNome()))
                .collect(Collectors.toList());

        if (paisesDisponiveis.size() < 4) {
            throw new RuntimeException("Não existem países suficientes.");
        }

        Collections.shuffle(paisesDisponiveis);

        Pais pais = paisesDisponiveis.get(0);

        String modalidade = normalizar(partida.getCategoria().getNome());

        Pergunta pergunta = new Pergunta();
        pergunta.setCategoria(partida.getCategoria());
        pergunta.setRespostaPais(pais.getNome());
        pergunta.setDificuldade("NORMAL");

        PerguntaJogoDTO dto = new PerguntaJogoDTO();

        dto.setId(pergunta.getId());

        if (modalidade.contains("BANDEIRAS DE PAISES")) {

            pergunta.setEnunciado(
                    "Qual é a bandeira de " + pais.getNome() + "?"
            );

            pergunta.setImagemUrl(null);

            List<String> opcoes = paisesDisponiveis
                    .stream()
                    .limit(4)
                    .map(Pais::getBandeiraPais)
                    .collect(Collectors.toList());

            Collections.shuffle(opcoes);

            dto.setEnunciado(pergunta.getEnunciado());
            dto.setImagemUrl(null);
            dto.setOpcoes(opcoes);

        } else {

            pergunta.setEnunciado(
                    "Digite o nome deste país em inglês."
            );

            pergunta.setImagemUrl(pais.getBandeiraPais());

            dto.setEnunciado(pergunta.getEnunciado());
            dto.setImagemUrl(pais.getBandeiraPais());
            dto.setOpcoes(Collections.emptyList());
        }

        pergunta = perguntaRepository.save(pergunta);

        dto.setId(pergunta.getId());

        return dto;
    }

    // Registrar resposta ou pulo
    @Transactional
    public void registrarResposta(
            Long partidaId,
            Long perguntaId,
            String respostaDigitada,
            boolean pulou,
            String email) {

        Partida partida = buscarPartidaPorId(partidaId, email);

        if (partida.getFinalizada()) {
            throw new RuntimeException("Partida já finalizada.");
        }

        if (respostaRepository.countByPartidaId(partidaId) >= 10) {
            throw new RuntimeException("Limite de perguntas atingido.");
        }

        Pergunta pergunta = perguntaRepository.findById(perguntaId)
                .orElseThrow(() -> new RuntimeException("Pergunta não encontrada."));

        if (!pergunta.getCategoria().getId()
                .equals(partida.getCategoria().getId())) {
            throw new RuntimeException("Pergunta não pertence a esta partida.");
        }

        if (respostaRepository.existsByPartidaIdAndPerguntaId(
                partidaId, perguntaId)) {
            throw new RuntimeException("Pergunta já respondida.");
        }

        boolean acertou = false;

        if (!pulou && respostaDigitada != null) {

            String modalidade = normalizar(partida.getCategoria().getNome());

            if (modalidade.contains("BANDEIRAS DE PAISES")) {

                Pais pais = paisRepository
                        .findByNomeIgnoreCase(pergunta.getRespostaPais())
                        .orElseThrow(() -> new RuntimeException("País não encontrado."));

                acertou = pais.getBandeiraPais()
                        .equals(respostaDigitada.trim());

            } else {

                acertou = normalizar(pergunta.getRespostaPais())
                        .equals(normalizar(respostaDigitada));
            }
        }

        int penalidade = acertou ? 0 : 100;

        Resposta resposta = new Resposta();
        resposta.setPartida(partida);
        resposta.setPergunta(pergunta);
        resposta.setRespostaDigitada(respostaDigitada);
        resposta.setAcertou(acertou);
        resposta.setPulou(pulou);
        resposta.setPontosPerdidos(penalidade);

        respostaRepository.save(resposta);

        partida.setPontuacaoAtual(
                Math.max(0, partida.getPontuacaoAtual() - penalidade)
        );

        partidaRepository.save(partida);
    }

    // Finalizar partida
    @Transactional
    public Partida finalizarPartida(Long partidaId, String email) {

        Partida partida = buscarPartidaPorId(partidaId, email);

        if (partida.getFinalizada()) {
            throw new RuntimeException("Partida já finalizada.");
        }

        partida.setDataFim(LocalDateTime.now());

        long tempo = Duration.between(
                partida.getDataInicio(),
                partida.getDataFim()
        ).getSeconds();

        partida.setTempoSegundos(tempo);
        partida.setPontuacaoFinal(partida.getPontuacaoAtual());
        partida.setFinalizada(true);

        return partidaRepository.save(partida);
    }

    // Verificar modalidade
    private void verificarModalidade(String nome) {

        String modalidade = normalizar(nome);

        if (!modalidade.contains("BANDEIRAS DE PAISES")
                && !modalidade.contains("PAISES DE BANDEIRAS")) {

            throw new RuntimeException("Modalidade inválida.");
        }
    }

    // Normalizar texto para comparação
    private String normalizar(String texto) {

        return Normalizer.normalize(
                        texto == null ? "" : texto,
                        Normalizer.Form.NFD
                )
                .replaceAll("\\p{M}", "")
                .trim()
                .toUpperCase();
    }

    // Listar partidas
    public List<Partida> listarPartidas(String email) {
        return partidaRepository.findByUsuarioEmail(email);
    }

    // Buscar partida
    public Partida buscarPartidaPorId(Long id, String email) {

        return partidaRepository.findByIdAndUsuarioEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Partida não encontrada."));
    }

    // Excluir partida
    public void excluirPartida(Long id, String email) {

        Partida partida = buscarPartidaPorId(id, email);

        partidaRepository.delete(partida);
    }
}

