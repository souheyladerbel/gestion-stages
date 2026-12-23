package com.iit.gestionstages.controller.rest;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iit.gestionstages.dto.StageDTO;
import com.iit.gestionstages.service.StageService;

// API REST consommee par l'interface CSR (JavaScript)
@RestController
@RequestMapping("/api")
public class StageRestController {

    private final StageService stageService;

    public StageRestController(StageService stageService) {
        this.stageService = stageService;
    }

    // liste des stages (JSON)
    @GetMapping("/stages")
    public List<StageDTO> getStages() {
        return stageService.findAll().stream()
                .map(StageDTO::from)
                .collect(Collectors.toList());
    }

    // statistiques des stages par statut (JSON)
    @GetMapping("/statistiques")
    public Map<String, Long> getStatistiques() {
        return stageService.getStatistiques();
    }
}
