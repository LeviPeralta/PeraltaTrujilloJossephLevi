package com.examen.dados.repository;

import com.examen.dados.model.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida, Long> {

    List<Partida> findByJugadorId(Long jugadorId);
}
