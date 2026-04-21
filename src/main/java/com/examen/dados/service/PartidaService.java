package com.examen.dados.service;

import com.examen.dados.model.EstadoPartida;
import com.examen.dados.model.Jugador;
import com.examen.dados.model.Partida;
import com.examen.dados.model.Tiro;
import com.examen.dados.repository.JugadorRepository;
import com.examen.dados.repository.PartidaRepository;
import com.examen.dados.repository.TiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class PartidaService {

    @Autowired
    private PartidaRepository partidaRepository;

    @Autowired
    private JugadorRepository jugadorRepository;

    @Autowired
    private TiroRepository tiroRepository;

    private final Random random = new Random();

    public Partida iniciarPartida(Long jugadorId, double apuesta) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (!jugador.isActivo()) {
            throw new RuntimeException("El jugador no está activo");
        }

        if (jugador.getSaldo() < apuesta) {
            throw new RuntimeException("Saldo insuficiente");
        }

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);

        Partida partida = new Partida();
        partida.setFecha(LocalDateTime.now());
        partida.setEstado(EstadoPartida.EN_JUEGO);
        partida.setApuesta(apuesta);
        partida.setJugador(jugador);

        return partidaRepository.save(partida);
    }

    public Tiro realizarTiro(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        if (partida.getEstado() != EstadoPartida.EN_JUEGO) {
            throw new RuntimeException("La partida no está en juego");
        }

        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);

        if (suma == 7 || suma == 11) {
            tiro.setEsGanador(true);
            partida.setEstado(EstadoPartida.FINALIZADA);

            Jugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            jugadorRepository.save(jugador);

            partidaRepository.save(partida);
        } else if (suma == 2 || suma == 3 || suma == 12) {
            tiro.setEsGanador(false);
            partida.setEstado(EstadoPartida.FINALIZADA);
            partidaRepository.save(partida);
        } else {
            tiro.setEsGanador(false);
        }

        return tiroRepository.save(tiro);
    }

    public Partida finalizarPartidaManual(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        if (partida.getEstado() == EstadoPartida.FINALIZADA) {
            throw new RuntimeException("La partida ya está finalizada");
        }

        partida.setEstado(EstadoPartida.FINALIZADA);
        return partidaRepository.save(partida);
    }

    public List<Partida> obtenerHistorialPartidas(Long jugadorId) {
        return partidaRepository.findByJugadorId(jugadorId);
    }
}
