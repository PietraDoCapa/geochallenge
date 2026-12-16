package com.geochallenge.geochallenge.repository;

import com.geochallenge.geochallenge.Entity.Resposta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RespostaRepository extends JpaRepository<Resposta, Long> {

    List<Resposta> findByPartidaId(Long partidaId);

    boolean existsByPartidaIdAndPerguntaId(Long partidaId, Long perguntaId);

    long countByPartidaId(Long partidaId);

    List<Resposta> findByPartidaIdAndPerguntaRespostaPais(
            Long partidaId, String respostaPais);
}
