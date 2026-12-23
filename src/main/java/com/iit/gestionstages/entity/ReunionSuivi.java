package com.iit.gestionstages.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class ReunionSuivi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateReunion;
    private String objet;
    private String compteRendu;

    @ManyToOne
    @JsonIgnore
    private Stage stage;

    public ReunionSuivi() {
    }

    public ReunionSuivi(LocalDate dateReunion, String objet, String compteRendu) {
        this.dateReunion = dateReunion;
        this.objet = objet;
        this.compteRendu = compteRendu;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateReunion() { return dateReunion; }
    public void setDateReunion(LocalDate dateReunion) { this.dateReunion = dateReunion; }

    public String getObjet() { return objet; }
    public void setObjet(String objet) { this.objet = objet; }

    public String getCompteRendu() { return compteRendu; }
    public void setCompteRendu(String compteRendu) { this.compteRendu = compteRendu; }

    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
}
