package com.educe.proyecto.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.educe.proyecto.entity.Evidencia;
import com.educe.proyecto.repository.EvidenciaRepository;

@Service
public class EvidenciaService {

    @Autowired
    private EvidenciaRepository repository;

    public List<Evidencia> listar() {
        return repository.findAll();
    }

    public Evidencia guardar(Evidencia evidencia) {
        return repository.save(evidencia);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}