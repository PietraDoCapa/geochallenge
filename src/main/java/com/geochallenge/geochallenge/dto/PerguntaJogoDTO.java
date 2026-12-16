package com.geochallenge.geochallenge.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class PerguntaJogoDTO {

    private Long id;
    private String enunciado;
    private String imagemUrl;
    private List<String> opcoes;
}
