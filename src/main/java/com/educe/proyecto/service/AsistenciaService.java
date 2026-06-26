package com.educe.proyecto.service;

import com.educe.proyecto.entity.Asistencia;
import com.educe.proyecto.repository.AsistenciaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AsistenciaService {

    private final AsistenciaRepository repo;

    public AsistenciaService(AsistenciaRepository repo) {
        this.repo = repo;
    }

    public Asistencia guardar(Asistencia a) {
        return repo.save(a);
    }

    public List<Asistencia> listarTodos() {
        return repo.findAll();
    }

    public Asistencia buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Asistencia> buscarPorFecha(LocalDate fecha) {
        return repo.findByFecha(fecha);
    }

    public List<Asistencia> buscarPorModalidad(String modalidad) {
        return repo.findByModalidad(modalidad);
    }

    public List<Asistencia> buscarPorHorario(Long horarioIdHorario) {
        return repo.findByHorarioIdHorario(horarioIdHorario);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}