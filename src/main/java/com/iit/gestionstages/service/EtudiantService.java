package com.iit.gestionstages.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.entity.Etudiant;
import com.iit.gestionstages.repository.EnseignantRepository;
import com.iit.gestionstages.repository.EtudiantRepository;

@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final EnseignantRepository enseignantRepository;

    public EtudiantService(EtudiantRepository etudiantRepository,
            EnseignantRepository enseignantRepository) {
        this.etudiantRepository = etudiantRepository;
        this.enseignantRepository = enseignantRepository;
    }

    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    public Etudiant findById(Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    // retrouver l'etudiant connecte
    public Etudiant findByUsername(String username) {
        return etudiantRepository.findByUsername(username).orElse(null);
    }

    public Etudiant save(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    public void deleteById(Long id) {
        etudiantRepository.deleteById(id);
    }

    // les etudiants encadres par un enseignant donne
    public List<Etudiant> findByEncadrant(Enseignant enseignant) {
        return etudiantRepository.findByEncadrant(enseignant);
    }

    // affecter un enseignant encadrant a un etudiant (fonctionnalite Admin)
    public Etudiant affecterEncadrant(Long etudiantId, Long enseignantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId).orElse(null);
        Enseignant enseignant = enseignantRepository.findById(enseignantId).orElse(null);
        if (etudiant != null && enseignant != null) {
            etudiant.setEncadrant(enseignant);
            return etudiantRepository.save(etudiant);
        }
        return null;
    }
}
