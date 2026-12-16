package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fase;
    private String resultado;

    // ACTIVIDAD 2: la partida pertenece a un torneo (muchos a uno)
    @ManyToOne
    @JoinColumn(name = "torneo_id")
    private Torneo torneo;

    // ACTIVIDAD 2: equipo local y equipo visitante (dos FK a la tabla equipo)
    @ManyToOne
    @JoinColumn(name = "equipo_local_id")
    private Equipo equipoLocal;

    @ManyToOne
    @JoinColumn(name = "equipo_visitante_id")
    private Equipo equipoVisitante;
}