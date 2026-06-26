package com.educe.proyecto.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "evidencia")
public class Evidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idevidencia")
    private Integer idevidencia;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    @Column(name = "trabajos_idtrabajos")
    private Integer trabajosIdtrabajos;

    // --- GETTERS Y SETTERS ---
    public Integer getIdevidencia() { return idevidencia; }
    public void setIdevidencia(Integer idevidencia) { this.idevidencia = idevidencia; }

    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public Integer getTrabajosIdtrabajos() { return trabajosIdtrabajos; }
    public void setTrabajosIdtrabajos(Integer trabajosIdtrabajos) { this.trabajosIdtrabajos = trabajosIdtrabajos; }
}