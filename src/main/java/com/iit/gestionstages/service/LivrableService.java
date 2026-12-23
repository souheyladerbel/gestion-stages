package com.iit.gestionstages.service;

import org.springframework.stereotype.Service;

import com.iit.gestionstages.entity.Livrable;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.repository.LivrableRepository;
import com.iit.gestionstages.repository.StageRepository;

@Service
public class LivrableService {

    private final LivrableRepository livrableRepository;
    private final StageRepository stageRepository;

    public LivrableService(LivrableRepository livrableRepository,
            StageRepository stageRepository) {
        this.livrableRepository = livrableRepository;
        this.stageRepository = stageRepository;
    }

    public Livrable findById(Long id) {
        return livrableRepository.findById(id).orElse(null);
    }

    // l'etudiant depose un livrable (lien + description) sur son stage
    public Livrable deposer(Long stageId, Livrable livrable) {
        Stage stage = stageRepository.findById(stageId).orElse(null);
        if (stage == null) {
            return null;
        }
        livrable.setStage(stage);
        return livrableRepository.save(livrable);
    }

    public void deleteById(Long id) {
        livrableRepository.deleteById(id);
    }
}
