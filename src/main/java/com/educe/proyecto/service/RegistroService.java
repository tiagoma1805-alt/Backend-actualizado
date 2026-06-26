package com.educe.proyecto.service;

import com.educe.proyecto.entity.Registro;
import com.educe.proyecto.repository.RegistroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroService {

    @Autowired
    private RegistroRepository registroRepository;

    // Listar todos los registros
    public List<Registro> listarTodos() {
        return registroRepository.findAll();
    }

    // Buscar por ID
    public Optional<Registro> buscarPorId(Long id) {
        return registroRepository.findById(id);
    }

    // Guardar
    public Registro guardar(Registro registro) {
        return registroRepository.save(registro);
    }

    // Actualizar
    public Registro actualizar(Long id, Registro registroActualizado) {

        Registro registro = registroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado"));

        registro.setFechaRegistro(registroActualizado.getFechaRegistro());
        registro.setEstado(registroActualizado.getEstado());

        return registroRepository.save(registro);
    }

    // Eliminar
    public void eliminar(Long id) {
        registroRepository.deleteById(id);
    }
}