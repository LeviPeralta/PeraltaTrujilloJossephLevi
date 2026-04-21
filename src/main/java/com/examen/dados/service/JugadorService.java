package com.examen.dados.service;

import com.examen.dados.dto.JugadorDTO;
import com.examen.dados.model.Jugador;
import com.examen.dados.repository.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JugadorService {

    @Autowired
    private JugadorRepository jugadorRepository;

    public Jugador crearJugador(JugadorDTO dto) {
        Jugador jugador = new Jugador();
        jugador.setNombre(dto.getNombre());
        jugador.setSaldo(dto.getSaldo());
        jugador.setActivo(true);
        return jugadorRepository.save(jugador);
    }

    public Jugador recargarSaldo(Long jugadorId, double monto) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (monto <= 0) {
            throw new RuntimeException("El monto debe ser mayor a 0");
        }

        jugador.setSaldo(jugador.getSaldo() + monto);
        return jugadorRepository.save(jugador);
    }
}
