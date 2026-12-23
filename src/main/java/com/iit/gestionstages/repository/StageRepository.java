package com.iit.gestionstages.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.entity.StatutStage;

public interface StageRepository extends JpaRepository<Stage, Long> {

    // pour les statistiques : nombre de stages par statut
    long countByStatut(StatutStage statut);
}
