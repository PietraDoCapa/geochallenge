package com.geochallenge.geochallenge.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class PartidaDTO {

    private Long id;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private Integer pontuacaoFinal;
    private Long usuarioId;
    private Long categoriaId;
}