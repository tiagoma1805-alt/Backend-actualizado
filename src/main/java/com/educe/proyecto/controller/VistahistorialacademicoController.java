package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Vistahistorialacademico;
import com.educe.proyecto.service.VistahistorialacademicoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historial")
@Tag(name = "Vista Historial Academico")
public class VistahistorialacademicoController {

    private final VistahistorialacademicoService service;

    public VistahistorialacademicoController(VistahistorialacademicoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vistahistorialacademico> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/correo/{correo}")
    public List<Vistahistorialacademico> buscarPorCorreo(@PathVariable String correo) {
        return service.buscarPorCorreo(correo);
    }

    @GetMapping("/programa/{programa}")
    public List<Vistahistorialacademico> buscarPorPrograma(@PathVariable String programa) {
        return service.buscarPorPrograma(programa);
    }

    @GetMapping("/materia/{materia}")
    public List<Vistahistorialacademico> buscarPorMateria(@PathVariable String materia) {
        return service.buscarPorMateria(materia);
    }

    @GetMapping("/nombre/{nombre}")
    public List<Vistahistorialacademico> buscarPorNombre(@PathVariable String nombre) {
        return service.buscarPorNombre(nombre);
    }

    // Endpoint que usa el procedimiento almacenado
    @GetMapping("/procedimiento/{correo}")
    public List<Vistahistorialacademico> obtenerPorProcedimiento(@PathVariable String correo) {
        return service.obtenerHistorialPorProcedimiento(correo);
    }
}