package com.educe.proyecto.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "trabajos")
public class Trabajos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtrabajos")
    private Integer idtrabajos;

    @Column(name = "coloca_trabajo", length = 45)
    private String colocaTrabajo;

    @Column(name = "entrega_trabajo", length = 45)
    private String entregaTrabajo;

    @Column(name = "competencias_id_competencias")
    private Integer competenciasIdCompetencias;

    // --- GETTERS Y SETTERS ---
    public Integer getIdtrabajos() { return idtrabajos; }
    public void setIdtrabajos(Integer idtrabajos) { this.idtrabajos = idtrabajos; }

    public String getColocaTrabajo() { return colocaTrabajo; }
    public void setColocaTrabajo(String colocaTrabajo) { this.colocaTrabajo = colocaTrabajo; }

    public String getEntregaTrabajo() { return entregaTrabajo; }
    public void setEntregaTrabajo(String entregaTrabajo) { this.entregaTrabajo = entregaTrabajo; }

    public Integer getCompetenciasIdCompetencias() { return competenciasIdCompetencias; }
    public void setCompetenciasIdCompetencias(Integer competenciasIdCompetencias) { this.competenciasIdCompetencias = competenciasIdCompetencias; }
}