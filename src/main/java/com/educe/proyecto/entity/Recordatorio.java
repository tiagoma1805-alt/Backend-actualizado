package com.educe.proyecto.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "recordatorio", schema = "educe")
public class Recordatorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idrecordatorio")
    private Long idRecordatorio;

    private String titulo;

    private String descripcion;

    private LocalDate fecha;

    private LocalTime hora;

    @Column(name = "usuario_idusuario")
    private Long usuarioIdUsuario;

    public Long getIdRecordatorio() { return idRecordatorio; }
    public void setIdRecordatorio(Long idRecordatorio) { this.idRecordatorio = idRecordatorio; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public Long getUsuarioIdUsuario() { return usuarioIdUsuario; }
    public void setUsuarioIdUsuario(Long usuarioIdUsuario) { this.usuarioIdUsuario = usuarioIdUsuario; }
}