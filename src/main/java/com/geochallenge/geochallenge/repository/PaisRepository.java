package com.geochallenge.geochallenge.repository;

import com.geochallenge.geochallenge.Entity.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PaisRepository extends JpaRepository<Pais, Long> {

    Optional<Pais> findByNomeIgnoreCase(String nome);

    @Query(value = "SELECT * FROM paises ORDER BY RAND() LIMIT :quantidade", nativeQuery = true)
    List<Pais> buscarPaisesAleatorios(int quantidade);

}
