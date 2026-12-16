package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private int edad;
    //private String nombreEquipo;

    // PROBLEMA: el equipo se guarda como texto. Se repite y se escribe distinto.
    // PASO 1: cambiar nombreEquipo por la relación con Equipo (muchos a uno)
    // PASO 3: agregar el perfil gamer del jugador (uno a uno)

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;

    @OneToOne
    @JoinColumn(name = "perfil_id")
    private PerfilGamer perfil;
}
