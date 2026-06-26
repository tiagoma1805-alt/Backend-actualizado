package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Competencias;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompetenciasRepository extends JpaRepository<Competencias, Integer> {

    List<Competencias> findByMateria(String materia);

    List<Competencias> findByAmbiente(String ambiente);

    List<Competencias> findByFichaIdficha(Integer fichaIdficha);
}