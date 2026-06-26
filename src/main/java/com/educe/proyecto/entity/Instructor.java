package com.educe.proyecto.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "instructor")
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_instructor")
    private Long idInstructor;

    private String nombre;
    private String apellido;

    @Column(unique = true)
    private String email;

    @Column(name = "contrasena")   // ← corregido: sin ñ
    private String contrasena;

    private Integer edad;                        // ← nuevo
    @Column(name = "nro_documento")
    private String nroDocumento;                 // ← nuevo

    public Instructor() {}

    // Getters y Setters existentes...
    public Long getIdInstructor() { return idInstructor; }
    public void setIdInstructor(Long idInstructor) { this.idInstructor = idInstructor; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    // Nuevos getters y setters
    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public String getNroDocumento() { return nroDocumento; }
    public void setNroDocumento(String nroDocumento) { this.nroDocumento = nroDocumento; }
}