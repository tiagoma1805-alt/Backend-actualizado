package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Calificaciones;
import com.educe.proyecto.service.CalificacionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calificaciones")
// @CrossOrigin(origins = "*")   // ← Elimina o comenta
public class CalificacionesController {

    @Autowired
    private CalificacionesService calificacionesService;

    @GetMapping
    public List<Calificaciones> listarTodas() {
        return calificacionesService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Calificaciones> buscarPorId(@PathVariable Long id) {
        return calificacionesService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Calificaciones guardar(@RequestBody Calificaciones calificacion) {
        return calificacionesService.guardar(calificacion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Calificaciones> actualizar(@PathVariable Long id, @RequestBody Calificaciones calificacionActualizada) {
        try {
            Calificaciones calificacion = calificacionesService.actualizar(id, calificacionActualizada);
            return ResponseEntity.ok(calificacion);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (calificacionesService.buscarPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        calificacionesService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}