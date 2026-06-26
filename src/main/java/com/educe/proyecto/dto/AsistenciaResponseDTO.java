package com.educe.proyecto.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AsistenciaResponseDTO {

    private LocalTime horaIngreso;
    private LocalDate fecha;
    private String modalidad;
    private Long horarioIdHorario;

    public AsistenciaResponseDTO(LocalTime horaIngreso,
            LocalDate fecha,
            String modalidad,
            Long horarioIdHorario) {
        this.horaIngreso = horaIngreso;
        this.fecha = fecha;
        this.modalidad = modalidad;
        this.horarioIdHorario = horarioIdHorario;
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