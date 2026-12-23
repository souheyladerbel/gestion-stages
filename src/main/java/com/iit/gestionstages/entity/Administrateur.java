package com.iit.gestionstages.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public class Administrateur extends Utilisateur {

    public Administrateur() {
    }

    public Administrateur(String nom, String prenom, String email, String username, String password) {
        super(nom, prenom, email, username, password);
    }
}
