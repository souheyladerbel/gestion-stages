package com.iit.gestionstages.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iit.gestionstages.entity.Observation;

public interface ObservationRepository extends JpaRepository<Observation, Long> {
}
