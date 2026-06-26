package com.educe.proyecto.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.educe.proyecto.entity.Evidencia;
import com.educe.proyecto.service.EvidenciaService;

@RestController
@RequestMapping("/evidencias")
public class EvidenciaController {

    @Autowired
    private EvidenciaService service;

    @GetMapping
    public List<Evidencia> listar() {
        return service.listar();
    }

    @PostMapping
    public Evidencia guardar(@RequestBody Evidencia evidencia) {
        return service.guardar(evidencia);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}