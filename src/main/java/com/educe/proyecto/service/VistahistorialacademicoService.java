package com.educe.proyecto.service;

import com.educe.proyecto.entity.Vistahistorialacademico;
import com.educe.proyecto.repository.VistahistorialacademicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VistahistorialacademicoService {

    private final VistahistorialacademicoRepository repository;

    public VistahistorialacademicoService(VistahistorialacademicoRepository repository) {
        this.repository = repository;
    }

    public List<Vistahistorialacademico> listarTodos() {
        return repository.findAll();
    }

    public List<Vistahistorialacademico> buscarPorCorreo(String correo) {
        return repository.findByCorreo(correo);
    }

    public List<Vistahistorialacademico> buscarPorPrograma(String programa) {
        return repository.findByPrograma(programa);
    }

    public List<Vistahistorialacademico> buscarPorMateria(String materia) {
        return repository.findByMateria(materia);
    }

    public List<Vistahistorialacademico> buscarPorNombre(String nombre) {
        return repository.findByNombre(nombre);
    }

    // Nuevo método que llama al procedimiento almacenado
    public List<Vistahistorialacademico> obtenerHistorialPorProcedimiento(String correo) {
        return repository.obtenerHistorialPorProcedimiento(correo);
    }
}