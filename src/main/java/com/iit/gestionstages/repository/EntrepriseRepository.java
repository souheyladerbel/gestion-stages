package com.iit.gestionstages.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iit.gestionstages.entity.Entreprise;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
}
