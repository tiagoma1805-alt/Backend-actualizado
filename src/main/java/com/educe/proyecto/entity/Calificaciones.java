package com.educe.proyecto.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "calificaciones", schema = "educe")
public class Calificaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcalificaciones")
    private Long idCalificaciones;

    private Integer nota;

    private String observacion;

    @Column(name = "evidencia_idevidencia")
    private Long evidenciaIdEvidencia;

    public Long getIdCalificaciones() {
        return idCalificaciones;
    }

    public void setIdCalificaciones(Long idCalificaciones) {
        this.idCalificaciones = idCalificaciones;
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

    public Long getEvidenciaIdEvidencia() {
        return evidenciaIdEvidencia;
    }

    public void setEvidenciaIdEvidencia(Long evidenciaIdEvidencia) {
        this.evidenciaIdEvidencia = evidenciaIdEvidencia;
    }
}