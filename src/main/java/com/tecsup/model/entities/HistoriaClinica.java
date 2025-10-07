package com.tecsup.model.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "idHistoriaClinica")
    private Integer idHistoria;

    @OneToOne
    @JoinColumn(name = "idPaciente")
    private Paciente paciente;

    private LocalDate fechaApertura = LocalDate.now();
    private String observaciones;


    @OneToMany(mappedBy = "historiaClinica", cascade = CascadeType.ALL)
    private List<AntecedenteMedico> antecedentes;



    public Integer getIdHistoria() { return idHistoria; }
    public void setIdHistoria(Integer idHistoria) { this.idHistoria = idHistoria; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public LocalDate getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(LocalDate fechaApertura) { this.fechaApertura = fechaApertura; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public List<AntecedenteMedico> getAntecedentes() { return antecedentes; }
    public void setAntecedentes(List<AntecedenteMedico> antecedentes) { this.antecedentes = antecedentes; }
}