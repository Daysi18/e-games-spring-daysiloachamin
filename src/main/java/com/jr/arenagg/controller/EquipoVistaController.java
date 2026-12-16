package com.jr.arenagg.controller;

import com.jr.arenagg.model.Entrenador;
import com.jr.arenagg.model.Equipo;
import com.jr.arenagg.service.EntrenadorService;
import com.jr.arenagg.service.EquipoService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/equipos")
public class EquipoVistaController {

    private final EquipoService equipoService;
    private final EntrenadorService entrenadorService;

    public EquipoVistaController(EquipoService equipoService,
                                 EntrenadorService entrenadorService) {
        this.equipoService = equipoService;
        this.entrenadorService = entrenadorService;
    }

    // LISTA
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("equipos", equipoService.traerTodos());
        return "equipos/lista";
    }

    // FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("equipo", new Equipo());
        model.addAttribute("entrenadores", entrenadorService.traerTodos());
        return "equipos/formulario";
    }

    // FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        return equipoService.traerUno(id)
                .map(equipo -> {
                    model.addAttribute("equipo", equipo);
                    model.addAttribute("entrenadores", entrenadorService.traerTodos());
                    return "equipos/formulario";
                })
                .orElse("redirect:/equipos");
    }

    // GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute Equipo equipo,
            @RequestParam(required = false) Integer entrenadorId
    ) {
        if (entrenadorId != null) {

            // Comprobar que el entrenador no esté asignado a OTRO equipo
            if (equipoService.entrenadorOcupado(entrenadorId, equipo.getId())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Ese entrenador ya está asignado a otro equipo"
                );
            }

            Entrenador entrenador = entrenadorService.traerUno(entrenadorId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "No existe el entrenador seleccionado"
                    ));
            equipo.setEntrenador(entrenador);

        } else {
            equipo.setEntrenador(null);
        }

        equipoService.guardar(equipo);
        return "redirect:/equipos";
    }

    // ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        equipoService.eliminar(id);
        return "redirect:/equipos";
    }
}