package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long> {

    Optional<Administrador> findByCorreo(String correo);

    List<Administrador> findByRol(String rol);

    List<Administrador> findByEstado(String estado);

    List<Administrador> findByNombreContainingIgnoreCase(String nombre);
}