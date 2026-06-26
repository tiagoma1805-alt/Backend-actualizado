package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Auditoriaadmin;
import com.educe.proyecto.repository.AuditoriaadminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/auditorias")
// @CrossOrigin(origins = "*")   // ← Elimina o comenta esta línea
public class AuditoriaadminController {

    @Autowired
    private AuditoriaadminRepository auditoriaadminRepository;

    @GetMapping
    public List<Auditoriaadmin> listarTodas() {
        return auditoriaadminRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Auditoriaadmin> buscarPorId(@PathVariable Integer id) {
        Optional<Auditoriaadmin> auditoria = auditoriaadminRepository.findById(id);
        return auditoria.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Auditoriaadmin crear(@RequestBody Auditoriaadmin auditoria) {
        return auditoriaadminRepository.save(auditoria);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Auditoriaadmin> actualizar(@PathVariable Integer id, @RequestBody Auditoriaadmin datosActualizados) {
        Optional<Auditoriaadmin> auditoriaExistente = auditoriaadminRepository.findById(id);
        if (auditoriaExistente.isPresent()) {
            Auditoriaadmin auditoria = auditoriaExistente.get();
            auditoria.setAdministradorId(datosActualizados.getAdministradorId());
            auditoria.setAccion(datosActualizados.getAccion());
            auditoria.setTablaAfectada(datosActualizados.getTablaAfectada());
            auditoria.setRegistroId(datosActualizados.getRegistroId());
            auditoria.setFecha(datosActualizados.getFecha());
            return ResponseEntity.ok(auditoriaadminRepository.save(auditoria));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!auditoriaadminRepository.existsById(id)) return ResponseEntity.notFound().build();
        auditoriaadminRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}