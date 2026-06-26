package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Vistahistorialacademico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VistahistorialacademicoRepository
        extends JpaRepository<Vistahistorialacademico, String> {

    List<Vistahistorialacademico> findByCorreo(String correo);

    List<Vistahistorialacademico> findByPrograma(String programa);

    List<Vistahistorialacademico> findByMateria(String materia);

    List<Vistahistorialacademico> findByNombre(String nombre);

    // Método que llama al procedimiento almacenado
    @Query(value = "CALL SP_ObtenerHistorialAprendiz(:correo)", nativeQuery = true)
    List<Vistahistorialacademico> obtenerHistorialPorProcedimiento(@Param("correo") String correo);
}