package com.iit.gestionstages.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Observation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contenu;
    private String recommandation;
    private LocalDate dateObservation;

    @ManyToOne
    @JsonIgnore
    private Stage stage;

    public Observation() {
    }

    public Observation(String contenu, String recommandation, LocalDate dateObservation) {
        this.contenu = contenu;
        this.recommandation = recommandation;
        this.dateObservation = dateObservation;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContenu() { return contenu; }
    public void setContenu(String contenu) { this.contenu = contenu; }

    public String getRecommandation() { return recommandation; }
    public void setRecommandation(String recommandation) { this.recommandation = recommandation; }

    public LocalDate getDateObservation() { return dateObservation; }
    public void setDateObservation(LocalDate dateObservation) { this.dateObservation = dateObservation; }

    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
}
