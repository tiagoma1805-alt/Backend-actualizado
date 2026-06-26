package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Aula;
import com.educe.proyecto.service.AulaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aulas")
// @CrossOrigin(origins = "*")   // ← Elimina o comenta
public class AulaController {

    @Autowired
    private AulaService aulaService;

    @GetMapping
    public List<Aula> listarTodas() {
        return aulaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aula> buscarPorId(@PathVariable Long id) {
        return aulaService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Aula guardar(@RequestBody Aula aula) {
        return aulaService.guardar(aula);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aula> actualizar(@PathVariable Long id, @RequestBody Aula aulaActualizada) {
        try {
            Aula aula = aulaService.actualizar(id, aulaActualizada);
            return ResponseEntity.ok(aula);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (aulaService.buscarPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        aulaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}