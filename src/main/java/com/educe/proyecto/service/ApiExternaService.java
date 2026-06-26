package com.educe.proyecto.service;

import com.educe.proyecto.dto.ExternalUserDTO;
import com.educe.proyecto.entity.Aprendiz;
import com.educe.proyecto.repository.AprendizRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ApiExternaService {

    private final AprendizRepository aprendizRepository;
    private final RestTemplate restTemplate;

    private static final String API_URL = "https://jsonplaceholder.typicode.com/users";

    public ApiExternaService(AprendizRepository aprendizRepository) {
        this.aprendizRepository = aprendizRepository;
        this.restTemplate = new RestTemplate();
    }

    public List<ExternalUserDTO> consultarUsuariosExternos() {
        ExternalUserDTO[] usuarios = restTemplate.getForObject(
                API_URL, ExternalUserDTO[].class);
        return Arrays.asList(usuarios != null ? usuarios : new ExternalUserDTO[0]);
    }

    public String importarComoAprendices() {
        List<ExternalUserDTO> externos = consultarUsuariosExternos();
        for (ExternalUserDTO dto : externos) {
            Aprendiz aprendiz = new Aprendiz();
            aprendiz.setNombre(dto.getName());
            aprendiz.setUsername(dto.getUsername());
            aprendiz.setEmail(dto.getEmail());
            aprendiz.setTelefono(dto.getPhone());
            aprendizRepository.save(aprendiz);
        }
        return "Se importaron " + externos.size() + " aprendices correctamente";
    }
}