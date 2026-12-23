package com.iit.gestionstages.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.entity.StatutStage;
import com.iit.gestionstages.repository.StageRepository;

@Service
public class StageService {

    private final StageRepository stageRepository;

    public StageService(StageRepository stageRepository) {
        this.stageRepository = stageRepository;
    }

    public List<Stage> findAll() {
        return stageRepository.findAll();
    }

    public Stage findById(Long id) {
        return stageRepository.findById(id).orElse(null);
    }

    public Stage save(Stage stage) {
        return stageRepository.save(stage);
    }

    public void deleteById(Long id) {
        stageRepository.deleteById(id);
    }

    // statistiques des stages par statut (fonctionnalite Admin)
    public Map<String, Long> getStatistiques() {
        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("total", stageRepository.count());
        for (StatutStage statut : StatutStage.values()) {
            stats.put(statut.name(), stageRepository.countByStatut(statut));
        }
        return stats;
    }
}
