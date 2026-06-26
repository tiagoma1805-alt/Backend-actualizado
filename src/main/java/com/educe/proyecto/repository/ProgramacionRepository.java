package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Programacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgramacionRepository extends JpaRepository<Programacion, Long> {

    List<Programacion> findByInstructorId(Long instructorId);
}