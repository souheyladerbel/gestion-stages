package com.iit.gestionstages.service;

import org.springframework.stereotype.Service;

import com.iit.gestionstages.entity.Observation;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.repository.ObservationRepository;
import com.iit.gestionstages.repository.StageRepository;

@Service
public class ObservationService {

    private final ObservationRepository observationRepository;
    private final StageRepository stageRepository;

    public ObservationService(ObservationRepository observationRepository,
            StageRepository stageRepository) {
        this.observationRepository = observationRepository;
        this.stageRepository = stageRepository;
    }

    public Observation findById(Long id) {
        return observationRepository.findById(id).orElse(null);
    }

    // l'enseignant ajoute une observation / recommandation sur un stage
    public Observation ajouter(Long stageId, Observation observation) {
        Stage stage = stageRepository.findById(stageId).orElse(null);
        if (stage == null) {
            return null;
        }
        observation.setStage(stage);
        return observationRepository.save(observation);
    }

    public void deleteById(Long id) {
        observationRepository.deleteById(id);
    }
}
