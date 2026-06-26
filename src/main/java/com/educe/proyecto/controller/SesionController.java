package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Sesion;
import com.educe.proyecto.service.SesionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sesiones")
@Tag(name = "Sesiones", description = "Gestión de sesiones de usuarios del sistema")
public class SesionController {

    private final SesionService service;

    public SesionController(SesionService service) {
        this.service = service;
    }

    @Operation(summary = "Registrar sesión")
    @PostMapping
    public Sesion crear(@RequestBody Sesion sesion) {
        return service.guardar(sesion);
    }

    @Operation(summary = "Listar todas las sesiones")
    @GetMapping
    public List<Sesion> listar() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar sesión por ID")
    @GetMapping("/{id}")
    public Sesion buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Buscar sesiones por usuario")
    @GetMapping("/usuario/{usuarioId}")
    public List<Sesion> buscarPorUsuario(@PathVariable Integer usuarioId) {
        return service.buscarPorUsuario(usuarioId);
    }

    @Operation(summary = "Buscar sesiones entre dos fechas")
    @GetMapping("/entre-fechas")
    public List<Sesion> buscarEntreFechas(
            @RequestParam LocalDateTime fechaInicio,
            @RequestParam LocalDateTime fechaFin) {
        return service.buscarEntreFechas(fechaInicio, fechaFin);
    }

    @Operation(summary = "Buscar sesiones de un usuario entre dos fechas")
    @GetMapping("/usuario/{usuarioId}/entre-fechas")
    public List<Sesion> buscarPorUsuarioEntreFechas(
            @PathVariable Integer usuarioId,
            @RequestParam LocalDateTime fechaInicio,
            @RequestParam LocalDateTime fechaFin) {
        return service.buscarPorUsuarioEntreFechas(usuarioId, fechaInicio, fechaFin);
    }

    @Operation(summary = "Buscar sesiones recientes de un usuario")
    @GetMapping("/usuario/{usuarioId}/recientes")
    public List<Sesion> buscarRecientesPorUsuario(@PathVariable Integer usuarioId) {
        return service.buscarRecientesPorUsuario(usuarioId);
    }

    @Operation(summary = "Eliminar sesión")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "Sesión eliminada correctamente";
    }
}