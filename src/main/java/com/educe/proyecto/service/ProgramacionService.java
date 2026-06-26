package com.educe.proyecto.service;

import com.educe.proyecto.entity.Programacion;
import com.educe.proyecto.repository.ProgramacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProgramacionService {

    private final ProgramacionRepository programacionRepository;

    public ProgramacionService(ProgramacionRepository programacionRepository) {
        this.programacionRepository = programacionRepository;
    }

    public List<Programacion> listarTodas() {
        return programacionRepository.findAll();
    }

    public Optional<Programacion> buscarPorId(Long id) {
        return programacionRepository.findById(id);
    }

    public Programacion guardar(Programacion programacion) {
        return programacionRepository.save(programacion);
    }

    public Programacion actualizar(Long id, Programacion data) {

        Programacion p = programacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe"));

        p.setFecha(data.getFecha());
        p.setHora(data.getHora());
        p.setInstructorId(data.getInstructorId());

        return programacionRepository.save(p);
    }

    public void eliminar(Long id) {
        programacionRepository.deleteById(id);
    }

    public List<Programacion> listarPorInstructor(Long instructorId) {
        return programacionRepository.findByInstructorId(instructorId);
    }
}