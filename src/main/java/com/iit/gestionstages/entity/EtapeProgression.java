package com.iit.gestionstages.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class EtapeProgression {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private int pourcentage;      // avancement 0..100
    private boolean validee;      // validee par l'encadrant
    private LocalDate dateValidation;

    @ManyToOne
    @JsonIgnore
    private Stage stage;

    public EtapeProgression() {
    }

    public EtapeProgression(String titre, String description, int pourcentage) {
        this.titre = titre;
        this.description = description;
        this.pourcentage = pourcentage;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getPourcentage() { return pourcentage; }
    public void setPourcentage(int pourcentage) { this.pourcentage = pourcentage; }

    public boolean isValidee() { return validee; }
    public void setValidee(boolean validee) { this.validee = validee; }

    public LocalDate getDateValidation() { return dateValidation; }
    public void setDateValidation(LocalDate dateValidation) { this.dateValidation = dateValidation; }

    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
}
