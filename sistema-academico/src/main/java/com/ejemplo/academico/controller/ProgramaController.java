package com.ejemplo.academico.controller;

import com.ejemplo.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/programas")
public class ProgramaController {

    private final EstadisticasService estadisticas;

    public ProgramaController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public String listarProgramas() {
        estadisticas.incrementarProgramas();
        return "Listado de programas de formación del sistema académico";
    }
}
