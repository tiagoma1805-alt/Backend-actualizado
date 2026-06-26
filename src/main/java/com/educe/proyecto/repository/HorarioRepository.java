package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Horario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface HorarioRepository extends JpaRepository<Horario, Integer> {

    // Buscar por fecha
    List<Horario> findByFecha(LocalDate fecha);

    // Buscar por hora
    List<Horario> findByHora(LocalTime hora);

    // Buscar por jornada
    List<Horario> findByJornada(String jornada);

    // Buscar por ficha
    List<Horario> findByFichaIdficha(Integer fichaIdficha);

    // Buscar por fecha y jornada
    List<Horario> findByFechaAndJornada(LocalDate fecha, String jornada);

    // Buscar por ficha y jornada
    List<Horario> findByFichaIdfichaAndJornada(Integer fichaIdficha, String jornada);

    // Buscar por ficha y fecha
    List<Horario> findByFichaIdfichaAndFecha(Integer fichaIdficha, LocalDate fecha);

    // Buscar por ficha, fecha y jornada
    List<Horario> findByFichaIdfichaAndFechaAndJornada(Integer fichaIdficha,
            LocalDate fecha,
            String jornada);

    // Buscar por fecha entre un rango
    List<Horario> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);

    // Buscar por ficha entre dos fechas
    List<Horario> findByFichaIdfichaAndFechaBetween(Integer fichaIdficha,
            LocalDate fechaInicio,
            LocalDate fechaFin);

    // Buscar por hora antes de una hora específica
    List<Horario> findByHoraBefore(LocalTime hora);

    // Buscar por hora después de una hora específica
    List<Horario> findByHoraAfter(LocalTime hora);

    // Verificar si existe horario para una ficha en una fecha y jornada
    boolean existsByFichaIdfichaAndFechaAndJornada(Integer fichaIdficha,
            LocalDate fecha,
            String jornada);

    // Contar horarios por ficha
    long countByFichaIdficha(Integer fichaIdficha);

    // Contar horarios por jornada
    long countByJornada(String jornada);

    // Contar horarios por fecha
    long countByFecha(LocalDate fecha);
}