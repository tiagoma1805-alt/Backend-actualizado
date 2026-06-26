package com.educe.proyecto.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "horario")
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idhorario")
    private Integer idHorario;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "hora")
    private LocalTime hora;

    @Column(name = "jornada")
    private String jornada;

    @Column(name = "ficha_idficha")
    private Integer fichaIdficha;

    // Constructor vacío
    public Horario() {
    }

    // Constructor con parámetros
    public Horario(LocalDate fecha, LocalTime hora,
            String jornada, Integer fichaIdficha) {
        this.fecha = fecha;
        this.hora = hora;
        this.jornada = jornada;
        this.fichaIdficha = fichaIdficha;
    }

    // Getters y Setters
    public Integer getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(Integer idHorario) {
        this.idHorario = idHorario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public Integer getFichaIdficha() {
        return fichaIdficha;
    }

    public void setFichaIdficha(Integer fichaIdficha) {
        this.fichaIdficha = fichaIdficha;
    }
}