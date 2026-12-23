package com.iit.gestionstages.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
@DiscriminatorValue("ENSEIGNANT")
public class Enseignant extends Utilisateur {

    private String specialite;
    private String grade;

    // un enseignant encadre plusieurs etudiants
    @OneToMany(mappedBy = "encadrant")
    @JsonIgnore
    private List<Etudiant> etudiants = new ArrayList<>();

    public Enseignant() {
    }

    public Enseignant(String nom, String prenom, String email, String username, String password,
            String specialite, String grade) {
        super(nom, prenom, email, username, password);
        this.specialite = specialite;
        this.grade = grade;
    }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public List<Etudiant> getEtudiants() { return etudiants; }
    public void setEtudiants(List<Etudiant> etudiants) { this.etudiants = etudiants; }
}
