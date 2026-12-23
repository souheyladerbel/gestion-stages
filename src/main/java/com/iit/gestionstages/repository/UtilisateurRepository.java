package com.iit.gestionstages.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iit.gestionstages.entity.Utilisateur;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    // utilise par la securite pour retrouver un utilisateur par son login
    Optional<Utilisateur> findByUsername(String username);
}
