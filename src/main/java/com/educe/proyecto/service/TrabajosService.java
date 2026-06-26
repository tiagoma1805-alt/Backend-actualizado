package com.educe.proyecto.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.educe.proyecto.entity.Trabajos;
import com.educe.proyecto.repository.TrabajosRepository;

@Service
public class TrabajosService {

    private final TrabajosRepository repo;

    public TrabajosService(TrabajosRepository repo) {
        this.repo = repo;
    }

    public Trabajos guardar(Trabajos t) {
        return repo.save(t);
    }

    public List<Trabajos> listarTodos() {
        return repo.findAll();
    }

    public Trabajos buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Trabajos> buscarPorNombre(String colocaTrabajo) {
        return repo.findByColocaTrabajo(colocaTrabajo);
    }

    public List<Trabajos> buscarPorFechaEntrega(String entregaTrabajo) {
        return repo.findByEntregaTrabajo(entregaTrabajo);
    }

    public List<Trabajos> buscarPorCompetencia(Integer competenciasIdCompetencias) {
        return repo.findByCompetenciasIdCompetencias(competenciasIdCompetencias);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}