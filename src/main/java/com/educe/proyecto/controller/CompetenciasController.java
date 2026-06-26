package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Competencias;
import com.educe.proyecto.service.CompetenciasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/competencias")
@Tag(name = "Competencias", description = "Gestión de competencias")
public class CompetenciasController {

    private final CompetenciasService service;

    public CompetenciasController(CompetenciasService service) {
        this.service = service;
    }

    @Operation(summary = "Registrar competencia")
    @PostMapping
    public Competencias crear(@RequestBody Competencias competencia) {
        return service.guardar(competencia);
    }

    @Operation(summary = "Listar todas las competencias")
    @GetMapping
    public List<Competencias> listar() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar competencia por ID")
    @GetMapping("/{id}")
    public Competencias buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Buscar competencias por materia")
    @GetMapping("/materia/{materia}")
    public List<Competencias> buscarPorMateria(@PathVariable String materia) {
        return service.buscarPorMateria(materia);
    }

    @Operation(summary = "Buscar competencias por ambiente")
    @GetMapping("/ambiente/{ambiente}")
    public List<Competencias> buscarPorAmbiente(@PathVariable String ambiente) {
        return service.buscarPorAmbiente(ambiente);
    }

    @Operation(summary = "Buscar competencias por ficha")
    @GetMapping("/ficha/{fichaIdFicha}")
    public List<Competencias> buscarPorFicha(@PathVariable Integer fichaIdFicha) {
        return service.buscarPorFichaId(fichaIdFicha);
    }

    @Operation(summary = "Eliminar competencia")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "Competencia eliminada correctamente";
    }
}