package com.iit.gestionstages.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.entity.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    // les etudiants encadres par un enseignant donne
    List<Etudiant> findByEncadrant(Enseignant encadrant);

    // retrouver l'etudiant connecte par son identifiant
    Optional<Etudiant> findByUsername(String username);
}
