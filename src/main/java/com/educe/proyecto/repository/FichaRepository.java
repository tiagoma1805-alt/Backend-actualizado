package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Ficha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FichaRepository extends JpaRepository<Ficha, Integer> {

    // Buscar por programa
    List<Ficha> findByPrograma(String programa);

    // Buscar por programa que contenga un texto
    List<Ficha> findByProgramaContaining(String texto);

    // Buscar por tipo de formación
    List<Ficha> findByFormacion(String formacion);

    // Buscar por modalidad
    List<Ficha> findByModalidad(String modalidad);

    // Buscar por formación y modalidad
    List<Ficha> findByFormacionAndModalidad(String formacion, String modalidad);

    // Buscar por programa y modalidad
    List<Ficha> findByProgramaAndModalidad(String programa, String modalidad);

    // Buscar por programa y formación
    List<Ficha> findByProgramaAndFormacion(String programa, String formacion);

    // Buscar por cantidad exacta de aprendices
    List<Ficha> findByCantidadAprendiz(Integer cantidadAprendiz);

    // Buscar fichas con cantidad de aprendices mayor o igual
    List<Ficha> findByCantidadAprendizGreaterThanEqual(Integer cantidadAprendiz);

    // Buscar fichas con cantidad de aprendices menor o igual
    List<Ficha> findByCantidadAprendizLessThanEqual(Integer cantidadAprendiz);

    // Buscar fichas con cantidad de aprendices entre dos valores
    List<Ficha> findByCantidadAprendizBetween(Integer min, Integer max);

    // Verificar si existe una ficha por programa y formación
    boolean existsByProgramaAndFormacion(String programa, String formacion);

    // Contar fichas por modalidad
    long countByModalidad(String modalidad);

    // Contar fichas por formación
    long countByFormacion(String formacion);

    // Contar fichas por programa
    long countByPrograma(String programa);
}