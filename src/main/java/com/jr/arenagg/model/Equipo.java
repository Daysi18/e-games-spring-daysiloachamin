package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String pais;

    // ACTIVIDAD 1: cada equipo tiene un entrenador (uno a uno)
    @OneToOne
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;
}