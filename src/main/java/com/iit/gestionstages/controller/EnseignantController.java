package com.iit.gestionstages.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.entity.Observation;
import com.iit.gestionstages.entity.ReunionSuivi;
import com.iit.gestionstages.service.EnseignantService;
import com.iit.gestionstages.service.EtapeProgressionService;
import com.iit.gestionstages.service.EtudiantService;
import com.iit.gestionstages.service.ObservationService;
import com.iit.gestionstages.service.ReunionSuiviService;
import com.iit.gestionstages.service.StageService;

@Controller
@RequestMapping("/enseignant")
public class EnseignantController {

    private final EnseignantService enseignantService;
    private final EtudiantService etudiantService;
    private final StageService stageService;
    private final EtapeProgressionService etapeService;
    private final ReunionSuiviService reunionService;
    private final ObservationService observationService;

    public EnseignantController(EnseignantService enseignantService, EtudiantService etudiantService,
            StageService stageService, EtapeProgressionService etapeService,
            ReunionSuiviService reunionService, ObservationService observationService) {
        this.enseignantService = enseignantService;
        this.etudiantService = etudiantService;
        this.stageService = stageService;
        this.etapeService = etapeService;
        this.reunionService = reunionService;
        this.observationService = observationService;
    }

    // tableau de bord : les etudiants encadres
    @GetMapping
    public String dashboard(Model model, Authentication auth) {
        Enseignant enseignant = enseignantService.findByUsername(auth.getName());
        model.addAttribute("enseignant", enseignant);
        model.addAttribute("etudiants",
                enseignant != null ? etudiantService.findByEncadrant(enseignant) : null);
        return "enseignant/dashboard";
    }

    // detail du stage d'un etudiant (etapes, reunions, observations, livrables)
    @GetMapping("/stages/{id}")
    public String stage(@PathVariable Long id, Model model) {
        model.addAttribute("stage", stageService.findById(id));
        model.addAttribute("reunion", new ReunionSuivi());
        model.addAttribute("observation", new Observation());
        return "enseignant/stage";
    }

    // valider une etape de progression
    @PostMapping("/etapes/{id}/valider")
    public String validerEtape(@PathVariable Long id) {
        etapeService.valider(id);
        Long stageId = etapeService.findById(id).getStage().getId();
        return "redirect:/enseignant/stages/" + stageId;
    }

    // ajouter une reunion de suivi
    @PostMapping("/stages/{stageId}/reunions")
    public String ajouterReunion(@PathVariable Long stageId, @ModelAttribute ReunionSuivi reunion) {
        reunionService.ajouter(stageId, reunion);
        return "redirect:/enseignant/stages/" + stageId;
    }

    // ajouter une observation / recommandation
    @PostMapping("/stages/{stageId}/observations")
    public String ajouterObservation(@PathVariable Long stageId, @ModelAttribute Observation observation) {
        observationService.ajouter(stageId, observation);
        return "redirect:/enseignant/stages/" + stageId;
    }
}
