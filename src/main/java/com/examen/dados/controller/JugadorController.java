package com.examen.dados.controller;

import com.examen.dados.dto.JugadorDTO;
import com.examen.dados.dto.RecargarSaldoDTO;
import com.examen.dados.model.Jugador;
import com.examen.dados.service.JugadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    @Autowired
    private JugadorService jugadorService;

    @PostMapping
    public ResponseEntity<Jugador> crearJugador(@Valid @RequestBody JugadorDTO dto) {
        return ResponseEntity.ok(jugadorService.crearJugador(dto));
    }

    @PutMapping("/{id}/recargar")
    public ResponseEntity<Jugador> recargarSaldo(
            @PathVariable Long id,
            @Valid @RequestBody RecargarSaldoDTO dto) {
        return ResponseEntity.ok(jugadorService.recargarSaldo(id, dto.getMonto()));
    }
}
