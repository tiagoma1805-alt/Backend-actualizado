package com.educe.proyecto.controller;

import com.educe.proyecto.dto.LoginRequest;
import com.educe.proyecto.service.Loginservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private Loginservice loginservice;

    @PostMapping("/login")
    public Map<String, Object> login(
            @RequestBody LoginRequest request) {

        return loginservice.login(request);
    }
}