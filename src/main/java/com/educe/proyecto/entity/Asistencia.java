package com.educe.proyecto.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "asistencia", schema = "educe")
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idasistencia")
    private Long idAsistencia;

    @Column(name = "hora_ingreso")
    private LocalTime horaIngreso;

    private LocalDate fecha;

    private String modalidad;

    @Column(name = "horario_idhorario")
    private Long horarioIdHorario;

    public Long getIdAsistencia() {
        return idAsistencia;
    }

    public void setIdAsistencia(Long idAsistencia) {
        this.idAsistencia = idAsistencia;
    }

    public LocalTime getHoraIngreso() {
        return horaIngreso;
    }

    public void setHoraIngreso(LocalTime horaIngreso) {
        this.horaIngreso = horaIngreso;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public Long getHorarioIdHorario() {
        return horarioIdHorario;
    }

    public void setHorarioIdHorario(Long horarioIdHorario) {
        this.horarioIdHorario = horarioIdHorario;
    }
}