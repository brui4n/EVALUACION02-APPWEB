package com.tecsup.model.entities;

import jakarta.persistence.*;

@Entity
public class AntecedenteMedico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAntecedenteMedico")
    private Integer idAntecedente;

    @ManyToOne
    @JoinColumn(name = "idHistoria")
    private HistoriaClinica historiaClinica;

    @Enumerated(EnumType.STRING)
    private Tipo tipo;

    private String descripcion;




    public enum Tipo { ALERGIAS, ENFERMEDADES_PREVIAS, CIRUGIAS }

    public Integer getIdAntecedente() { return idAntecedente; }
    public void setIdAntecedente(Integer idAntecedente) { this.idAntecedente = idAntecedente; }

    public HistoriaClinica getHistoriaClinica() { return historiaClinica; }
    public void setHistoriaClinica(HistoriaClinica historiaClinica) { this.historiaClinica = historiaClinica; }

    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}