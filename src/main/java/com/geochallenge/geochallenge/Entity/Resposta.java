package com.geochallenge.geochallenge.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "respostas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Resposta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "resposta_digitada", columnDefinition = "TEXT")
    private String respostaDigitada;

    @Column
    private Boolean acertou;

    @Column
    private Boolean pulou;

    @Column(name = "pontos_perdidos")
    private Integer pontosPerdidos;

    @ManyToOne
    @JoinColumn(name = "partida_id", nullable = false)
    private Partida partida;

    @ManyToOne
    @JoinColumn(name = "pergunta_id", nullable = false)
    private Pergunta pergunta;
}