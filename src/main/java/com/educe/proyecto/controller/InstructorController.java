package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Instructor;
import com.educe.proyecto.service.InstructorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructores")
// @CrossOrigin(origins = "*")   // ← Elimina o comenta
@Tag(name = "Instructores", description = "Gestión de instructores")
public class InstructorController {

    private final InstructorService service;

    public InstructorController(InstructorService service) {
        this.service = service;
    }

    @Operation(summary = "Registrar instructor")
    @PostMapping
    public Instructor crear(@RequestBody Instructor instructor) {
        return service.guardar(instructor);
    }

    @Operation(summary = "Listar instructores")
    @GetMapping
    public List<Instructor> listar() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar instructor por ID")
    @GetMapping("/{id}")
    public Instructor buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Buscar por nombre")
    @GetMapping("/nombre/{nombre}")
    public List<Instructor> buscarPorNombre(@PathVariable String nombre) {
        return service.buscarPorNombre(nombre);
    }

    @Operation(summary = "Buscar por apellido")
    @GetMapping("/apellido/{apellido}")
    public List<Instructor> buscarPorApellido(@PathVariable String apellido) {
        return service.buscarPorApellido(apellido);
    }

    @Operation(summary = "Buscar por email")
    @GetMapping("/email/{email}")
    public Instructor buscarPorEmail(@PathVariable String email) {
        return service.buscarPorEmail(email);
    }

    @Operation(summary = "Eliminar instructor")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Instructor eliminado correctamente";
    }
}