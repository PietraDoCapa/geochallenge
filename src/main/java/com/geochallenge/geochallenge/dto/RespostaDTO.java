package com.geochallenge.geochallenge.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RespostaDTO {

    private Long id;
    private String respostaDigitada;
    private Boolean acertou;
    private Boolean pulou;
    private Integer pontosPerdidos;
    private Long partidaId;
    private Long perguntaId;
}