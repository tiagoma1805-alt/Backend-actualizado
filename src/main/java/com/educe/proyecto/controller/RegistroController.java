package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Registro;
import com.educe.proyecto.service.RegistroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registros")
// @CrossOrigin(origins = "*")   // ← Elimina o comenta
public class RegistroController {

    @Autowired
    private RegistroService registroService;

    @GetMapping
    public List<Registro> listarTodos() {
        return registroService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Registro> buscarPorId(@PathVariable Long id) {
        return registroService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Registro guardar(@RequestBody Registro registro) {
        return registroService.guardar(registro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Registro> actualizar(@PathVariable Long id, @RequestBody Registro registroActualizado) {
        try {
            Registro registro = registroService.actualizar(id, registroActualizado);
            return ResponseEntity.ok(registro);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (registroService.buscarPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        registroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}