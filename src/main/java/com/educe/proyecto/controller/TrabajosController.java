package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Trabajos;
import com.educe.proyecto.service.TrabajosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trabajos")
@Tag(name = "Trabajos", description = "Gestion de trabajos")
public class TrabajosController {

    private final TrabajosService service;

    public TrabajosController(TrabajosService service) {
        this.service = service;
    }

    @Operation(summary = "Registrar trabajo")
    @PostMapping
    public Trabajos crear(@RequestBody Trabajos trabajo) {
        return service.guardar(trabajo);
    }

    @Operation(summary = "Listar todos los trabajos")
    @GetMapping
    public List<Trabajos> listar() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar trabajo por ID")
    @GetMapping("/{id}")
    public Trabajos buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Buscar trabajos por nombre")
    @GetMapping("/nombre/{colocaTrabajo}")
    public List<Trabajos> buscarPorNombre(@PathVariable String colocaTrabajo) {
        return service.buscarPorNombre(colocaTrabajo);
    }

    @Operation(summary = "Buscar trabajos por fecha de entrega")
    @GetMapping("/fecha/{entregaTrabajo}")
    public List<Trabajos> buscarPorFechaEntrega(@PathVariable String entregaTrabajo) {
        return service.buscarPorFechaEntrega(entregaTrabajo);
    }

    @Operation(summary = "Buscar trabajos por competencia")
    @GetMapping("/competencia/{competenciasIdCompetencias}")
    public List<Trabajos> buscarPorCompetencia(@PathVariable Integer competenciasIdCompetencias) {
        return service.buscarPorCompetencia(competenciasIdCompetencias);
    }

    @Operation(summary = "Eliminar trabajo")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Trabajo eliminado correctamente";
    }
}