package com.ejemplo.academico.controller;

import com.ejemplo.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticasController {

    private final EstadisticasService estadisticas;

    public EstadisticasController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public String obtenerEstadisticas() {
        return "=== Estadísticas Globales del Sistema Académico ===" +
               "\nConsultas de aprendices:   " + estadisticas.getTotalAprendices() +
               "\nConsultas de instructores: " + estadisticas.getTotalInstructores() +
               "\nConsultas de programas:    " + estadisticas.getTotalProgramas() +
               "\n--------------------------------------------------" +
               "\nTotal de consultas:        " + estadisticas.getTotalConsultas();
    }
}
