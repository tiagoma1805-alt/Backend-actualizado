package com.educe.proyecto.service;

import com.educe.proyecto.entity.Aula;
import com.educe.proyecto.repository.AulaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AulaService {

    @Autowired
    private AulaRepository aulaRepository;

    public List<Aula> listarTodas() {
        return aulaRepository.findAll();
    }

    public Optional<Aula> buscarPorId(Long id) {
        return aulaRepository.findById(id);
    }

    public Aula guardar(Aula aula) {
        return aulaRepository.save(aula);
    }

    public Aula actualizar(Long id, Aula aulaActualizada) {

        Aula aula = aulaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aula no encontrada"));

        aula.setNombreAula(aulaActualizada.getNombreAula());
        aula.setCapacidad(aulaActualizada.getCapacidad());

        return aulaRepository.save(aula);
    }

    public void eliminar(Long id) {
        aulaRepository.deleteById(id);
    }
}