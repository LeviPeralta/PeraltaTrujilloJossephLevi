package com.examen.dados.controller;

import com.examen.dados.dto.IniciarPartidaDTO;
import com.examen.dados.model.Partida;
import com.examen.dados.model.Tiro;
import com.examen.dados.service.PartidaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partidas")
public class PartidaController {

    @Autowired
    private PartidaService partidaService;

    @PostMapping
    public ResponseEntity<Partida> iniciarPartida(@Valid @RequestBody IniciarPartidaDTO dto) {
        return ResponseEntity.ok(
                partidaService.iniciarPartida(dto.getJugadorId(), dto.getApuesta())
        );
    }

    @PostMapping("/{id}/tiro")
    public ResponseEntity<Tiro> realizarTiro(@PathVariable Long id) {
        return ResponseEntity.ok(partidaService.realizarTiro(id));
    }

    @PutMapping("/{id}/finalizar")
    public ResponseEntity<Partida> finalizarPartidaManual(@PathVariable Long id) {
        return ResponseEntity.ok(partidaService.finalizarPartidaManual(id));
    }

    @GetMapping("/jugador/{jugadorId}")
    public ResponseEntity<List<Partida>> obtenerHistorial(@PathVariable Long jugadorId) {
        return ResponseEntity.ok(partidaService.obtenerHistorialPartidas(jugadorId));
    }
}
