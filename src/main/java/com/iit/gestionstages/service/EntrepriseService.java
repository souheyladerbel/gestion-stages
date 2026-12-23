package com.iit.gestionstages.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.iit.gestionstages.entity.Entreprise;
import com.iit.gestionstages.repository.EntrepriseRepository;

@Service
public class EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;

    public EntrepriseService(EntrepriseRepository entrepriseRepository) {
        this.entrepriseRepository = entrepriseRepository;
    }

    public List<Entreprise> findAll() {
        return entrepriseRepository.findAll();
    }

    public Entreprise findById(Long id) {
        return entrepriseRepository.findById(id).orElse(null);
    }

    public Entreprise save(Entreprise entreprise) {
        return entrepriseRepository.save(entreprise);
    }

    public void deleteById(Long id) {
        entrepriseRepository.deleteById(id);
    }
}
