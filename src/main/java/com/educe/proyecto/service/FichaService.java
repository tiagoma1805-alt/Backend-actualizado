package com.educe.proyecto.service;

import com.educe.proyecto.entity.Ficha;
import com.educe.proyecto.repository.FichaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FichaService {

    private final FichaRepository repo;

    public FichaService(FichaRepository repo) {
        this.repo = repo;
    }

    // Guardar ficha
    public Ficha guardar(Ficha ficha) {
        return repo.save(ficha);
    }

    // Listar todas las fichas
    public List<Ficha> listarTodos() {
        return repo.findAll();
    }

    // Buscar por ID
    public Ficha buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Buscar por programa
    public List<Ficha> buscarPorPrograma(String programa) {
        return repo.findByPrograma(programa);
    }

    // Buscar por formación
    public List<Ficha> buscarPorFormacion(String formacion) {
        return repo.findByFormacion(formacion);
    }

    // Buscar por modalidad
    public List<Ficha> buscarPorModalidad(String modalidad) {
        return repo.findByModalidad(modalidad);
    }

    // Buscar por cantidad mínima de aprendices
    public List<Ficha> buscarPorCapacidadMinima(Integer cantidad) {
        return repo.findByCantidadAprendizGreaterThanEqual(cantidad);
    }

    // Eliminar ficha
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}