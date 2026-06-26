package com.educe.proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.educe.proyecto.entity.Evidencia;

@Repository
public interface EvidenciaRepository extends JpaRepository<Evidencia, Integer> {
}