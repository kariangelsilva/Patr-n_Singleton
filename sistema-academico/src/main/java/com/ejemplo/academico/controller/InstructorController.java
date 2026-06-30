package com.ejemplo.academico.controller;

import com.ejemplo.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/instructores")
public class InstructorController {

    private final EstadisticasService estadisticas;

    public InstructorController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public String listarInstructores() {
        estadisticas.incrementarInstructores();
        return "Listado de instructores del sistema académico";
    }
}
