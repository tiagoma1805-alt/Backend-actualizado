package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Recordatorio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface RecordatorioRepository extends JpaRepository<Recordatorio, Long> {

    List<Recordatorio> findByTitulo(String titulo);

    List<Recordatorio> findByFecha(LocalDate fecha);

    List<Recordatorio> findByFechaBetween(LocalDate inicio, LocalDate fin);

    List<Recordatorio> findByUsuarioIdUsuario(Long usuarioIdUsuario);
}