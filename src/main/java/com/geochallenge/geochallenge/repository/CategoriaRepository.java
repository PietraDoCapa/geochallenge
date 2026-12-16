package com.geochallenge.geochallenge.repository;

import com.geochallenge.geochallenge.Entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}