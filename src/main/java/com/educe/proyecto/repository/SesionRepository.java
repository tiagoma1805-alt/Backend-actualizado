package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Sesion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SesionRepository extends JpaRepository<Sesion, Integer> {

    // Buscar por usuario
    List<Sesion> findByUsuarioIdusuario(Integer usuarioIdusuario);

    // Buscar por fecha de inicio
    List<Sesion> findByFechaInicio(LocalDateTime fechaInicio);

    // Buscar entre dos fechas
    List<Sesion> findByFechaInicioBetween(LocalDateTime fechaInicio,
            LocalDateTime fechaFin);

    // Buscar por usuario entre dos fechas
    List<Sesion> findByUsuarioIdusuarioAndFechaInicioBetween(Integer usuarioIdusuario,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin);

    // Buscar recientes por usuario ordenados por fecha descendente
    List<Sesion> findByUsuarioIdusuarioOrderByFechaInicioDesc(Integer usuarioIdusuario);

    // Verificar si existe sesión de un usuario
    boolean existsByUsuarioIdusuario(Integer usuarioIdusuario);

    // Contar sesiones por usuario
    long countByUsuarioIdusuario(Integer usuarioIdusuario);
}