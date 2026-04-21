package com.examen.dados.repository;

import com.examen.dados.model.Tiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiroRepository extends JpaRepository<Tiro, Long> {
}
