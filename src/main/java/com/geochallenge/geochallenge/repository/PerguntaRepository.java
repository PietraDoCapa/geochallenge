package com.geochallenge.geochallenge.repository;

import com.geochallenge.geochallenge.Entity.Pergunta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PerguntaRepository extends JpaRepository<Pergunta, Long> {

    List<Pergunta> findByCategoriaId(Long categoriaId);
}
