package com.jr.arenagg.controller;

import com.jr.arenagg.model.Equipo;
import com.jr.arenagg.model.Jugador;
import com.jr.arenagg.service.EquipoService;
import com.jr.arenagg.service.JugadorService;
import com.jr.arenagg.service.PerfilGamerService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/jugadores")
public class JugadorVistaController {

    private final JugadorService jugadorService;
    private final EquipoService equipoService;
    private final PerfilGamerService perfilGamerService;

    public JugadorVistaController(JugadorService jugadorService, EquipoService equipoService, PerfilGamerService perfilGamerService) {

        this.jugadorService = jugadorService;
        this.equipoService = equipoService;
        this.perfilGamerService = perfilGamerService;
    }

    //LISTA
    @GetMapping
    public String lista(Model model){
        model.addAttribute("jugadores", jugadorService.traerTodos());
        return "jugadores/lista";
    }

    //FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("jugador", new Jugador());
        model.addAttribute("equipos", equipoService.traerTodos());
        model.addAttribute("perfiles", perfilGamerService.traerTodos());
        return "jugadores/formulario";
    }

    //FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        return jugadorService.traerUno(id)
                .map(jugador -> {
                    model.addAttribute("jugador", jugador);
                    model.addAttribute("equipos", equipoService.traerTodos());
                    model.addAttribute("perfiles", perfilGamerService.traerTodos());
                    return "jugadores/formulario";
                })
                .orElse("redirect:/jugadores");
    }

    //GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute Jugador jugador,
            @RequestParam Integer equipoId,
            @RequestParam(required = false) Integer perfilId
    ) {
        Equipo equipo = equipoService.traerUno(equipoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe el equipo seleccionado"
                ));
        jugador.setEquipo(equipo);

        if (perfilId == null) {
            jugador.setPerfil(null);
        } else {
            jugador.setPerfil(perfilGamerService.traerUno(perfilId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "No existe el perfil seleccionado"
                    )));
        }

        jugadorService.guardar(jugador);
        return "redirect:/jugadores";
    }

    //ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        jugadorService.eliminar(id);
        return "redirect:/jugadores";
    }
}
