package com.iit.gestionstages.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
@DiscriminatorValue("ETUDIANT")
public class Etudiant extends Utilisateur {

    private String matricule;
    private String niveau;
    private String filiere;

    // l'enseignant qui encadre cet etudiant
    @ManyToOne
    private Enseignant encadrant;

    // le stage de l'etudiant (le cote proprietaire est Stage)
    @OneToOne(mappedBy = "etudiant")
    @JsonIgnore
    private Stage stage;

    public Etudiant() {
    }

    public Etudiant(String nom, String prenom, String email, String username, String password,
            String matricule, String niveau, String filiere) {
        super(nom, prenom, email, username, password);
        this.matricule = matricule;
        this.niveau = niveau;
        this.filiere = filiere;
    }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public String getFiliere() { return filiere; }
    public void setFiliere(String filiere) { this.filiere = filiere; }

    public Enseignant getEncadrant() { return encadrant; }
    public void setEncadrant(Enseignant encadrant) { this.encadrant = encadrant; }

    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
}
