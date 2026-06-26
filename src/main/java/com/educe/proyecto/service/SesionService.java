package com.educe.proyecto.service;

import com.educe.proyecto.entity.Sesion;
import com.educe.proyecto.repository.SesionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SesionService {

    private final SesionRepository repository;

    public SesionService(SesionRepository repository) {
        this.repository = repository;
    }

    public Sesion guardar(Sesion sesion) {
        return repository.save(sesion);
    }

    public List<Sesion> listarTodos() {
        return repository.findAll();
    }

    public Sesion buscarPorId(Integer id) {
        Optional<Sesion> sesion = repository.findById(id);
        return sesion.orElse(null);
    }

    public List<Sesion> buscarPorUsuario(Integer usuarioId) {
        return repository.findByUsuarioIdusuario(usuarioId);
    }

    public List<Sesion> buscarEntreFechas(
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) {

        return repository.findByFechaInicioBetween(
                fechaInicio,
                fechaFin);
    }

    public List<Sesion> buscarPorUsuarioEntreFechas(
            Integer usuarioId,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) {

        return repository.findByUsuarioIdusuarioAndFechaInicioBetween(
                usuarioId,
                fechaInicio,
                fechaFin);
    }

    public List<Sesion> buscarRecientesPorUsuario(Integer usuarioId) {
        return repository.findByUsuarioIdusuarioOrderByFechaInicioDesc(usuarioId);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}