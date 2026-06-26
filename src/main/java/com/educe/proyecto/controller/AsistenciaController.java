package com.educe.proyecto.controller;

import com.educe.proyecto.dto.AsistenciaResponseDTO;
import com.educe.proyecto.entity.Asistencia;
import com.educe.proyecto.service.AsistenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
@Tag(name = "Asistencias", description = "Gestion de asistencias")
public class AsistenciaController {

    private final AsistenciaService service;

    public AsistenciaController(AsistenciaService service) {
        this.service = service;
    }

    @Operation(summary = "Registrar asistencia")
    @PostMapping
    public AsistenciaResponseDTO crear(@RequestBody Asistencia asistencia) {

        Asistencia nuevaAsistencia = service.guardar(asistencia);

        return new AsistenciaResponseDTO(
                nuevaAsistencia.getHoraIngreso(),
                nuevaAsistencia.getFecha(),
                nuevaAsistencia.getModalidad(),
                nuevaAsistencia.getHorarioIdHorario());
    }

    @Operation(summary = "Listar todas las asistencias")
    @GetMapping
    public List<Asistencia> listar() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar asistencia por ID")
    @GetMapping("/{id}")
    public Asistencia buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Buscar asistencias por fecha")
    @GetMapping("/fecha/{fecha}")
    public List<Asistencia> buscarPorFecha(@PathVariable LocalDate fecha) {
        return service.buscarPorFecha(fecha);
    }

    @Operation(summary = "Buscar asistencias por modalidad")
    @GetMapping("/modalidad/{modalidad}")
    public List<Asistencia> buscarPorModalidad(@PathVariable String modalidad) {
        return service.buscarPorModalidad(modalidad);
    }

    @Operation(summary = "Buscar asistencias por horario")
    @GetMapping("/horario/{horarioIdHorario}")
    public List<Asistencia> buscarPorHorario(@PathVariable Long horarioIdHorario) {
        return service.buscarPorHorario(horarioIdHorario);
    }

    @Operation(summary = "Eliminar asistencia")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Asistencia eliminada correctamente";
    }
}