package com.educe.proyecto.controller;

import com.educe.proyecto.dto.ExternalUserDTO;
import com.educe.proyecto.service.ApiExternaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/externa")
@Tag(name = "Api Externa", description = "Consulta e importacion de usuarios externos")
public class ApiExternaController {

    private final ApiExternaService apiExternaService;

    public ApiExternaController(ApiExternaService apiExternaService) {
        this.apiExternaService = apiExternaService;
    }

    @Operation(summary = "Consultar usuarios externos sin guardar")
    @GetMapping("/usuarios")
    public ResponseEntity<List<ExternalUserDTO>> consultarUsuarios() {
        List<ExternalUserDTO> usuarios = apiExternaService.consultarUsuariosExternos();
        return ResponseEntity.ok(usuarios);
    }

    @Operation(summary = "Importar usuarios externos como aprendices")
    @PostMapping("/importar")
    public ResponseEntity<String> importar() {
        String resultado = apiExternaService.importarComoAprendices();
        return ResponseEntity.ok(resultado);
    }
}