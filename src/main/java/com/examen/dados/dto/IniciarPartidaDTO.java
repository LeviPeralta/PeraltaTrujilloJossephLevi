package com.examen.dados.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IniciarPartidaDTO {

    @NotNull(message = "El id del jugador es obligatorio")
    private Long jugadorId;

    @Positive(message = "La apuesta debe ser mayor a 0")
    private double apuesta;
}
