package com.iit.gestionstages.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iit.gestionstages.entity.Livrable;

public interface LivrableRepository extends JpaRepository<Livrable, Long> {
}
