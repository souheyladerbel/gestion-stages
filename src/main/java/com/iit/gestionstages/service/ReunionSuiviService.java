package com.iit.gestionstages.service;

import org.springframework.stereotype.Service;

import com.iit.gestionstages.entity.ReunionSuivi;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.repository.ReunionSuiviRepository;
import com.iit.gestionstages.repository.StageRepository;

@Service
public class ReunionSuiviService {

    private final ReunionSuiviRepository reunionRepository;
    private final StageRepository stageRepository;

    public ReunionSuiviService(ReunionSuiviRepository reunionRepository,
            StageRepository stageRepository) {
        this.reunionRepository = reunionRepository;
        this.stageRepository = stageRepository;
    }

    public ReunionSuivi findById(Long id) {
        return reunionRepository.findById(id).orElse(null);
    }

    // l'enseignant planifie/ajoute une reunion de suivi sur un stage
    public ReunionSuivi ajouter(Long stageId, ReunionSuivi reunion) {
        Stage stage = stageRepository.findById(stageId).orElse(null);
        if (stage == null) {
            return null;
        }
        reunion.setStage(stage);
        return reunionRepository.save(reunion);
    }

    public ReunionSuivi save(ReunionSuivi reunion) {
        return reunionRepository.save(reunion);
    }

    public void deleteById(Long id) {
        reunionRepository.deleteById(id);
    }
}
