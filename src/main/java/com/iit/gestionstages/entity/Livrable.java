package com.iit.gestionstages.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Livrable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String lien;          // lien vers le livrable
    private String description;
    private LocalDate dateDepot;

    @ManyToOne
    @JsonIgnore
    private Stage stage;

    public Livrable() {
    }

    public Livrable(String titre, String lien, String description, LocalDate dateDepot) {
        this.titre = titre;
        this.lien = lien;
        this.description = description;
        this.dateDepot = dateDepot;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getLien() { return lien; }
    public void setLien(String lien) { this.lien = lien; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDateDepot() { return dateDepot; }
    public void setDateDepot(LocalDate dateDepot) { this.dateDepot = dateDepot; }

    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
}
