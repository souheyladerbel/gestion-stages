package com.iit.gestionstages.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.iit.gestionstages.entity.EtapeProgression;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.repository.EtapeProgressionRepository;
import com.iit.gestionstages.repository.StageRepository;

@Service
public class EtapeProgressionService {

    private final EtapeProgressionRepository etapeRepository;
    private final StageRepository stageRepository;

    public EtapeProgressionService(EtapeProgressionRepository etapeRepository,
            StageRepository stageRepository) {
        this.etapeRepository = etapeRepository;
        this.stageRepository = stageRepository;
    }

    public EtapeProgression findById(Long id) {
        return etapeRepository.findById(id).orElse(null);
    }

    // l'etudiant declare une etape d'avancement sur son stage
    public EtapeProgression ajouterEtape(Long stageId, EtapeProgression etape) {
        Stage stage = stageRepository.findById(stageId).orElse(null);
        if (stage == null) {
            return null;
        }
        etape.setStage(stage);
        return etapeRepository.save(etape);
    }

    // l'enseignant valide une etape de progression
    public EtapeProgression valider(Long etapeId) {
        EtapeProgression etape = etapeRepository.findById(etapeId).orElse(null);
        if (etape != null) {
            etape.setValidee(true);
            etape.setDateValidation(LocalDate.now());
            return etapeRepository.save(etape);
        }
        return null;
    }

    public void deleteById(Long id) {
        etapeRepository.deleteById(id);
    }
}
