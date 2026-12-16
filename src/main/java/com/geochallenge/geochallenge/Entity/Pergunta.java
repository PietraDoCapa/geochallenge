package com.geochallenge.geochallenge.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "perguntas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Pergunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String enunciado;

    @Column(name = "imagem_url", length = 500)
    private String imagemUrl;

    @Column(name = "resposta_pais", length = 100)
    private String respostaPais;

    @Column(length = 20)
    private String dificuldade;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
}