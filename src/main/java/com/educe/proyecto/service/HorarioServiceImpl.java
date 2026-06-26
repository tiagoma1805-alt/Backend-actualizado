package com.educe.proyecto.service;

import com.educe.proyecto.entity.Horario;
import com.educe.proyecto.repository.HorarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class HorarioServiceImpl implements HorarioService {

    private final HorarioRepository repository;

    public HorarioServiceImpl(HorarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public Horario guardar(Horario horario) {
        return repository.save(horario);
    }

    @Override
    public List<Horario> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Horario buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Horario no encontrado con ID: " + id));
    }

    @Override
    public List<Horario> buscarPorFecha(LocalDate fecha) {
        return repository.findByFecha(fecha);
    }

    @Override
    public List<Horario> buscarPorJornada(String jornada) {
        return repository.findByJornada(jornada);
    }

    @Override
    public List<Horario> buscarPorFicha(Integer fichaId) {
        return repository.findByFichaIdficha(fichaId);
    }

    @Override
    public List<Horario> buscarPorRangoFecha(
            LocalDate inicio,
            LocalDate fin) {

        return repository.findByFechaBetween(
                inicio,
                fin);
    }

    @Override
    public void eliminar(Integer id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException(
                    "Horario no encontrado con ID: " + id);
        }

        repository.deleteById(id);
    }
}