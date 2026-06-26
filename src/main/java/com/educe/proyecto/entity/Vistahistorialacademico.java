package com.educe.proyecto.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

import java.time.LocalDate;

@Entity
@Immutable
@Table(name = "vista_historial_academico")
public class Vistahistorialacademico {

    @Id
    @Column(name = "correo")
    private String correo;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "programa")
    private String programa;

    @Column(name = "formacion")
    private String formacion;

    @Column(name = "materia")
    private String materia;

    @Column(name = "trabajo_asignado")
    private String trabajoAsignado;

    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    @Column(name = "nota")
    private Integer nota;

    @Column(name = "observacion")
    private String observacion;

    public Vistahistorialacademico() {
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public String getFormacion() {
        return formacion;
    }

    public void setFormacion(String formacion) {
        this.formacion = formacion;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String getTrabajoAsignado() {
        return trabajoAsignado;
    }

    public void setTrabajoAsignado(String trabajoAsignado) {
        this.trabajoAsignado = trabajoAsignado;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}