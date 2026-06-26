package com.educe.proyecto.service;

import com.educe.proyecto.entity.Instructor;
import com.educe.proyecto.repository.InstructorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository repo;

    public InstructorService(InstructorRepository repo) {
        this.repo = repo;
    }

    public Instructor guardar(Instructor instructor) {
        return repo.save(instructor);
    }

    public List<Instructor> listarTodos() {
        return repo.findAll();
    }

    public Instructor buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Instructor> buscarPorNombre(String nombre) {
        return repo.findByNombre(nombre);
    }

    public List<Instructor> buscarPorApellido(String apellido) {
        return repo.findByApellido(apellido);
    }

    public Instructor buscarPorEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}