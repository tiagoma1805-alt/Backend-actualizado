package com.educe.proyecto.service;

import com.educe.proyecto.entity.Calificaciones;
import com.educe.proyecto.repository.CalificacionesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CalificacionesService {

    @Autowired
    private CalificacionesRepository calificacionesRepository;

    // Listar todas las calificaciones
    public List<Calificaciones> listarTodas() {
        return calificacionesRepository.findAll();
    }

    // Buscar por ID
    public Optional<Calificaciones> buscarPorId(Long id) {
        return calificacionesRepository.findById(id);
    }

    // Guardar
    public Calificaciones guardar(Calificaciones calificacion) {
        return calificacionesRepository.save(calificacion);
    }

    // Actualizar
    public Calificaciones actualizar(Long id, Calificaciones calificacionActualizada) {

        Calificaciones calificacion = calificacionesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Calificación no encontrada"));

        calificacion.setNota(calificacionActualizada.getNota());
        calificacion.setObservacion(calificacionActualizada.getObservacion());
        calificacion.setEvidenciaIdEvidencia(
                calificacionActualizada.getEvidenciaIdEvidencia());

        return calificacionesRepository.save(calificacion);
    }

    // Eliminar
    public void eliminar(Long id) {
        calificacionesRepository.deleteById(id);
    }
}