package com.geochallenge.geochallenge.repository;

import com.geochallenge.geochallenge.Entity.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PartidaRepository extends JpaRepository<Partida, Long> {

    List<Partida> findByUsuarioEmail(String email);

    Optional<Partida> findByIdAndUsuarioEmail(Long id, String email);

    List<Partida> findByUsuarioEmailAndDataFimIsNull(String email);
}
