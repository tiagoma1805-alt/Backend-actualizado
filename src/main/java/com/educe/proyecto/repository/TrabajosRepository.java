package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Trabajos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrabajosRepository extends JpaRepository<Trabajos, Long> {

    List<Trabajos> findByColocaTrabajo(String colocaTrabajo);

    List<Trabajos> findByEntregaTrabajo(String entregaTrabajo);

    List<Trabajos> findByCompetenciasIdCompetencias(Integer competenciasIdCompetencias);
}