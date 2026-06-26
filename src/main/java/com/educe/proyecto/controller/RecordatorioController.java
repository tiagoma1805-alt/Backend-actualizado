package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Recordatorio;
import com.educe.proyecto.service.RecordatorioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/recordatorios")
@Tag(name = "Recordatorios", description = "Gestion de recordatorios")
public class RecordatorioController {

    private final RecordatorioService service;

    public RecordatorioController(RecordatorioService service) {
        this.service = service;
    }

    @Operation(summary = "Registrar recordatorio")
    @PostMapping
    public Recordatorio crear(@RequestBody Recordatorio recordatorio) {
        return service.guardar(recordatorio);
    }

    @Operation(summary = "Listar todos los recordatorios")
    @GetMapping
    public List<Recordatorio> listar() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar recordatorio por ID")
    @GetMapping("/{id}")
    public Recordatorio buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Buscar recordatorios por titulo")
    @GetMapping("/titulo/{titulo}")
    public List<Recordatorio> buscarPorTitulo(@PathVariable String titulo) {
        return service.buscarPorTitulo(titulo);
    }

    @Operation(summary = "Buscar recordatorios por fecha")
    @GetMapping("/fecha/{fecha}")
    public List<Recordatorio> buscarPorFecha(@PathVariable LocalDate fecha) {
        return service.buscarPorFecha(fecha);
    }

    @Operation(summary = "Buscar recordatorios por rango de fecha")
    @GetMapping("/rango")
    public List<Recordatorio> buscarPorRangoFecha(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin) {
        return service.buscarPorRangoFecha(inicio, fin);
    }

    @Operation(summary = "Buscar recordatorios por usuario")
    @GetMapping("/usuario/{usuarioIdUsuario}")
    public List<Recordatorio> buscarPorUsuario(@PathVariable Long usuarioIdUsuario) {
        return service.buscarPorUsuario(usuarioIdUsuario);
    }

    @Operation(summary = "Eliminar recordatorio")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Recordatorio eliminado correctamente";
    }
}