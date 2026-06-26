package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {

    List<Asistencia> findByFecha(LocalDate fecha);

    List<Asistencia> findByModalidad(String modalidad);

    List<Asistencia> findByHorarioIdHorario(Long horarioIdHorario);
}