package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Ficha;
import com.educe.proyecto.service.FichaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fichas")
public class FichaController {

    private final FichaService service;

    public FichaController(FichaService service) {
        this.service = service;
    }

    // Listar todas las fichas
    @GetMapping
    public List<Ficha> listar() {
        return service.listarTodos();
    }

    // Buscar ficha por ID
    @GetMapping("/{id}")
    public Ficha buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    // Crear ficha
    @PostMapping
    public Ficha guardar(@RequestBody Ficha ficha) {
        return service.guardar(ficha);
    }

    // Eliminar ficha
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "Ficha eliminada correctamente";
    }

    // Buscar por programa
    @GetMapping("/programa/{programa}")
    public List<Ficha> buscarPorPrograma(@PathVariable String programa) {
        return service.buscarPorPrograma(programa);
    }

    // Buscar por formación
    @GetMapping("/formacion/{formacion}")
    public List<Ficha> buscarPorFormacion(@PathVariable String formacion) {
        return service.buscarPorFormacion(formacion);
    }

    // Buscar por modalidad
    @GetMapping("/modalidad/{modalidad}")
    public List<Ficha> buscarPorModalidad(@PathVariable String modalidad) {
        return service.buscarPorModalidad(modalidad);
    }

    // Buscar por capacidad mínima
    @GetMapping("/capacidad/{cantidad}")
    public List<Ficha> buscarPorCapacidadMinima(@PathVariable Integer cantidad) {
        return service.buscarPorCapacidadMinima(cantidad);
    }
}