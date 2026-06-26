package com.educe.proyecto.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "competencias")
public class Competencias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_competencias")
    private Integer idCompetencias;

    @Column(name = "materia", length = 45)
    private String materia;

    @Column(name = "ambiente", length = 45)
    private String ambiente;

    @Column(name = "ficha_idficha")
    private Integer fichaIdficha;

    // --- GETTERS Y SETTERS ---
    public Integer getIdCompetencias() { return idCompetencias; }
    public void setIdCompetencias(Integer idCompetencias) { this.idCompetencias = idCompetencias; }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    public String getAmbiente() { return ambiente; }
    public void setAmbiente(String ambiente) { this.ambiente = ambiente; }

    public Integer getFichaIdficha() { return fichaIdficha; }
    public void setFichaIdficha(Integer fichaIdficha) { this.fichaIdficha = fichaIdficha; }
}