package com.geochallenge.geochallenge.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class PartidaJogoDTO {

    private Long id;
    private LocalDateTime dataInicio;
    private Long categoriaId;
}
