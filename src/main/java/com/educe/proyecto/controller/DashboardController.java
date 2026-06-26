package com.educe.proyecto.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.educe.proyecto.entity.Ficha;
import com.educe.proyecto.entity.Instructor;
import com.educe.proyecto.entity.Usuario;
import com.educe.proyecto.service.FichaService;
import com.educe.proyecto.service.InstructorService;
import com.educe.proyecto.service.UsuarioService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final UsuarioService usuarioService;
    private final InstructorService instructorService;
    private final FichaService fichaService;

    public DashboardController(UsuarioService usuarioService,
            InstructorService instructorService,
            FichaService fichaService) {
        this.usuarioService = usuarioService;
        this.instructorService = instructorService;
        this.fichaService = fichaService;
    }

    @GetMapping("/usuarios")
    public List<Usuario> usuarios() {
        return usuarioService.listarUsuarios();
    }

    @GetMapping("/instructores")
    public List<Instructor> instructores() {
        return instructorService.listarTodos();
    }

    @GetMapping("/fichas")
    public List<Ficha> fichas() {
        return fichaService.listarTodos();
    }

    @GetMapping("/all")
    public Map<String, Object> all() {
        Map<String, Object> data = new HashMap<>();
        data.put("usuarios", usuarioService.listarUsuarios());
        data.put("instructores", instructorService.listarTodos());
        data.put("fichas", fichaService.listarTodos());
        return data;
    }
}