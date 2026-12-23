package com.iit.gestionstages.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iit.gestionstages.entity.Enseignant;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {

    // retrouver l'enseignant connecte par son identifiant
    Optional<Enseignant> findByUsername(String username);
}
