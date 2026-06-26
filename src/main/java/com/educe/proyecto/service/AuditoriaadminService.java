package com.educe.proyecto.service;

import com.educe.proyecto.entity.Auditoriaadmin;
import com.educe.proyecto.repository.AuditoriaadminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuditoriaadminService {

    @Autowired
    private AuditoriaadminRepository auditoriaadminRepository;

    // Listar todas las auditorías
    public List<Auditoriaadmin> listarTodas() {
        return auditoriaadminRepository.findAll();
    }

    // Buscar por ID
    public Optional<Auditoriaadmin> buscarPorId(Integer id) {
        return auditoriaadminRepository.findById(id);
    }

    // Guardar
    public Auditoriaadmin guardar(Auditoriaadmin auditoria) {
        return auditoriaadminRepository.save(auditoria);
    }

    // Actualizar
    public Auditoriaadmin actualizar(Integer id, Auditoriaadmin auditoriaActualizada) {

        Auditoriaadmin auditoria = auditoriaadminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auditoría no encontrada"));

        auditoria.setAdministradorId(auditoriaActualizada.getAdministradorId());
        auditoria.setAccion(auditoriaActualizada.getAccion());
        auditoria.setTablaAfectada(auditoriaActualizada.getTablaAfectada());
        auditoria.setRegistroId(auditoriaActualizada.getRegistroId());
        auditoria.setFecha(auditoriaActualizada.getFecha());

        return auditoriaadminRepository.save(auditoria);
    }

    // Eliminar
    public void eliminar(Integer id) {
        auditoriaadminRepository.deleteById(id);
    }
}