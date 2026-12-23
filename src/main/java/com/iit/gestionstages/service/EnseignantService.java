package com.iit.gestionstages.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.repository.EnseignantRepository;

@Service
public class EnseignantService {

    private final EnseignantRepository enseignantRepository;

    public EnseignantService(EnseignantRepository enseignantRepository) {
        this.enseignantRepository = enseignantRepository;
    }

    public List<Enseignant> findAll() {
        return enseignantRepository.findAll();
    }

    public Enseignant findById(Long id) {
        return enseignantRepository.findById(id).orElse(null);
    }

    // retrouver l'enseignant connecte
    public Enseignant findByUsername(String username) {
        return enseignantRepository.findByUsername(username).orElse(null);
    }

    public Enseignant save(Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }

    public void deleteById(Long id) {
        enseignantRepository.deleteById(id);
    }
}
