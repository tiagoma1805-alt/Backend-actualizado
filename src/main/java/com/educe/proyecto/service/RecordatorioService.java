package com.educe.proyecto.service;

import com.educe.proyecto.entity.Recordatorio;
import com.educe.proyecto.repository.RecordatorioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RecordatorioService {

    private final RecordatorioRepository repo;

    public RecordatorioService(RecordatorioRepository repo) {
        this.repo = repo;
    }

    public Recordatorio guardar(Recordatorio r) {
        return repo.save(r);
    }

    public List<Recordatorio> listarTodos() {
        return repo.findAll();
    }

    public Recordatorio buscarPorId(Long id) {
        return repo.findById(id).orElse(null); // ✅ CORREGIDO: Long no Integer
    }

    public List<Recordatorio> buscarPorTitulo(String titulo) {
        return repo.findByTitulo(titulo);
    }

    public List<Recordatorio> buscarPorFecha(LocalDate fecha) {
        return repo.findByFecha(fecha);
    }

    public List<Recordatorio> buscarPorRangoFecha(LocalDate inicio, LocalDate fin) {
        return repo.findByFechaBetween(inicio, fin);
    }

    public List<Recordatorio> buscarPorUsuario(Long usuarioIdUsuario) {
        return repo.findByUsuarioIdUsuario(usuarioIdUsuario);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}