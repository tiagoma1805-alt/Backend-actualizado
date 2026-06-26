package com.educe.proyecto.service;

import com.educe.proyecto.entity.Competencias;
import com.educe.proyecto.repository.CompetenciasRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompetenciasService {

    private final CompetenciasRepository repo;

    public CompetenciasService(CompetenciasRepository repo) {
        this.repo = repo;
    }

    // Guardar competencia
    public Competencias guardar(Competencias competencia) {
        return repo.save(competencia);
    }

    // Listar todas las competencias
    public List<Competencias> listarTodos() {
        return repo.findAll();
    }

    // Buscar por ID
    public Competencias buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Eliminar por ID
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }

    // Buscar por materia
    public List<Competencias> buscarPorMateria(String materia) {
        return repo.findByMateria(materia);
    }

    // Buscar por ambiente
    public List<Competencias> buscarPorAmbiente(String ambiente) {
        return repo.findByAmbiente(ambiente);
    }

    // Buscar por ficha
    public List<Competencias> buscarPorFichaId(Integer fichaIdficha) {
        return repo.findByFichaIdficha(fichaIdficha);
    }
}