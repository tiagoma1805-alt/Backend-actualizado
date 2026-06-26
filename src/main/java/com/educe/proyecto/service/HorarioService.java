package com.educe.proyecto.service;

import com.educe.proyecto.entity.Horario;
import java.time.LocalDate;
import java.util.List;

public interface HorarioService {

    Horario guardar(Horario horario);

    List<Horario> listarTodos();

    Horario buscarPorId(Integer id);

    List<Horario> buscarPorFecha(LocalDate fecha);

    List<Horario> buscarPorJornada(String jornada);

    List<Horario> buscarPorFicha(Integer fichaId);

    List<Horario> buscarPorRangoFecha(LocalDate inicio, LocalDate fin);

    void eliminar(Integer id);
}