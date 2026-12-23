package com.iit.gestionstages.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Role {

    // le nom du role sert d'identifiant (ex : ROLE_ADMIN, ROLE_ENSEIGNANT, ROLE_ETUDIANT)
    @Id
    private String role;
    private String description;

    public Role() {
    }

    public Role(String role, String description) {
        this.role = role;
        this.description = description;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
