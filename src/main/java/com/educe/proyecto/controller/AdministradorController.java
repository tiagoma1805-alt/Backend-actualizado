package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Administrador;
import com.educe.proyecto.service.AdministradorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administradores")
@Tag(name = "Administradores", description = "Gestión de administradores del sistema")
public class AdministradorController {

    private final AdministradorService service;

    // Constructor
    public AdministradorController(AdministradorService service) {
        this.service = service;
    }

    // Crear administrador
    @Operation(summary = "Registrar administrador")
    @PostMapping
    public Administrador crear(@RequestBody Administrador administrador) {
        return service.guardar(administrador);
    }

    // Listar todos
    @Operation(summary = "Listar todos los administradores")
    @GetMapping
    public List<Administrador> listar() {
        return service.listarTodos();
    }

    // Buscar por ID
    @Operation(summary = "Buscar administrador por ID")
    @GetMapping("/{id}")
    public Administrador buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // Buscar por nombre
    @Operation(summary = "Buscar administradores por nombre")
    @GetMapping("/nombre/{nombre}")
    public List<Administrador> buscarPorNombre(@PathVariable String nombre) {
        return service.buscarPorNombre(nombre);
    }

    // Buscar por correo
    @Operation(summary = "Buscar administrador por correo")
    @GetMapping("/correo/{correo}")
    public Administrador buscarPorCorreo(@PathVariable String correo) {
        return service.buscarPorCorreo(correo);
    }

    // Buscar por rol
    @Operation(summary = "Buscar administradores por rol")
    @GetMapping("/rol/{rol}")
    public List<Administrador> buscarPorRol(@PathVariable String rol) {
        return service.buscarPorRol(rol);
    }

    // Buscar por estado
    @Operation(summary = "Buscar administradores por estado")
    @GetMapping("/estado/{estado}")
    public List<Administrador> buscarPorEstado(@PathVariable String estado) {
        return service.buscarPorEstado(estado);
    }

    // Eliminar administrador
    @Operation(summary = "Eliminar administrador")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Administrador eliminado correctamente";
    }
}