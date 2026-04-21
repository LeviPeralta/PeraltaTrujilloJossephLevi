package com.examen.dados.dto;

import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecargarSaldoDTO {

    @Positive(message = "El monto debe ser mayor a 0")
    private double monto;
}
