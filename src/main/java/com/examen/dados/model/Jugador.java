package com.examen.dados.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "jugador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private double saldo;

    private boolean activo;
}
