package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Auditoriaadmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditoriaadminRepository extends JpaRepository<Auditoriaadmin, Integer> {

}