package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Horario;
import com.educe.proyecto.service.HorarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/horarios")
@Tag(name = "Horarios", description = "Gestión de horarios")
public class HorarioController {

    private final HorarioService service;

    public HorarioController(HorarioService service) {
        this.service = service;
    }

    @Operation(summary = "Registrar horario")
    @PostMapping
    public Horario crear(@RequestBody Horario horario) {
        return service.guardar(horario);
    }

    @Operation(summary = "Listar todos los horarios")
    @GetMapping
    public List<Horario> listar() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar horario por ID")
    @GetMapping("/{id}")
    public Horario buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Buscar horarios por fecha")
    @GetMapping("/fecha/{fecha}")
    public List<Horario> buscarPorFecha(@PathVariable LocalDate fecha) {
        return service.buscarPorFecha(fecha);
    }

    @Operation(summary = "Buscar horarios por jornada")
    @GetMapping("/jornada/{jornada}")
    public List<Horario> buscarPorJornada(@PathVariable String jornada) {
        return service.buscarPorJornada(jornada);
    }

    @Operation(summary = "Buscar horarios por ficha")
    @GetMapping("/ficha/{fichaIdficha}")
    public List<Horario> buscarPorFicha(
            @PathVariable Integer fichaIdficha) {
        return service.buscarPorFicha(fichaIdficha);
    }

    @Operation(summary = "Buscar horarios por rango de fecha")
    @GetMapping("/rango")
    public List<Horario> buscarPorRangoFecha(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin) {

        return service.buscarPorRangoFecha(
                inicio,
                fin);
    }

    @Operation(summary = "Eliminar horario")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {

        service.eliminar(id);

        return "Horario eliminado correctamente";
    }
}
