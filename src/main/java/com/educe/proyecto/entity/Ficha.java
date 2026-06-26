package com.educe.proyecto.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ficha")
public class Ficha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idficha")
    private Integer idficha;

    @Column(name = "cantidad_aprendiz")
    private Integer cantidadAprendiz;

    @Column(name = "programa", length = 45)
    private String programa;

    @Column(name = "formacion", length = 45)
    private String formacion;

    @Column(name = "modalidad", length = 45)
    private String modalidad;

    // --- GETTERS Y SETTERS ---
    public Integer getIdficha() {
        return idficha;
    }

    public void setIdficha(Integer idficha) {
        this.idficha = idficha;
    }

    public Integer getCantidadAprendiz() {
        return cantidadAprendiz;
    }

    public void setCantidadAprendiz(Integer cantidadAprendiz) {
        this.cantidadAprendiz = cantidadAprendiz;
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

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }
}