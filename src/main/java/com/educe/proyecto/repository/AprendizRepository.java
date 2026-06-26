package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Aprendiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {

    boolean existsByEmail(String email);
}