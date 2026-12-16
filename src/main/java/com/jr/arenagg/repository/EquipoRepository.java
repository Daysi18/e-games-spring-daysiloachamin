package com.jr.arenagg.repository;

import com.jr.arenagg.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipoRepository extends JpaRepository<Equipo, Integer> {

    // Para comprobar si un entrenador ya está asignado a otro equipo
    boolean existsByEntrenadorIdAndIdNot(int entrenadorId, int equipoId);
}