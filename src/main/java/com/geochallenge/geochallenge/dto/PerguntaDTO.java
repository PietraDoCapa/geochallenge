package com.geochallenge.geochallenge.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PerguntaDTO {

    private Long id;
    private String enunciado;
    private String imagemUrl;
    private String respostaPais;
    private Long categoriaId;
}