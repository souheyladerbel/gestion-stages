package com.iit.gestionstages.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.entity.StatutStage;
import com.iit.gestionstages.service.EntrepriseService;
import com.iit.gestionstages.service.EtudiantService;
import com.iit.gestionstages.service.StageService;

@Controller
@RequestMapping("/admin/stages")
public class AdminStageController {

    private final StageService stageService;
    private final EtudiantService etudiantService;
    private final EntrepriseService entrepriseService;

    public AdminStageController(StageService stageService, EtudiantService etudiantService,
            EntrepriseService entrepriseService) {
        this.stageService = stageService;
        this.etudiantService = etudiantService;
        this.entrepriseService = entrepriseService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("stages", stageService.findAll());
        return "admin/stages/list";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        prepareForm(model, new Stage());
        return "admin/stages/form";
    }

    @GetMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        prepareForm(model, stageService.findById(id));
        return "admin/stages/form";
    }

    @PostMapping
    public String enregistrer(@ModelAttribute Stage form,
            @RequestParam(required = false) Long etudiantId,
            @RequestParam(required = false) Long entrepriseId) {
        Stage stage;
        if (form.getId() != null) {
            // modification : recharger le stage existant (conserve etapes, reunions, observations, livrables)
            stage = stageService.findById(form.getId());
        } else {
            stage = new Stage();
        }
        stage.setSujet(form.getSujet());
        stage.setDescription(form.getDescription());
        stage.setDateDebut(form.getDateDebut());
        stage.setDateFin(form.getDateFin());
        stage.setStatut(form.getStatut());
        // associer l'etudiant et l'entreprise choisis
        stage.setEtudiant(etudiantId != null ? etudiantService.findById(etudiantId) : null);
        stage.setEntreprise(entrepriseId != null ? entrepriseService.findById(entrepriseId) : null);
        stageService.save(stage);
        return "redirect:/admin/stages";
    }

    @GetMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id) {
        stageService.deleteById(id);
        return "redirect:/admin/stages";
    }

    // champs communs aux formulaires (listes deroulantes + statuts)
    private void prepareForm(Model model, Stage stage) {
        model.addAttribute("stage", stage);
        model.addAttribute("etudiants", etudiantService.findAll());
        model.addAttribute("entreprises", entrepriseService.findAll());
        model.addAttribute("statuts", StatutStage.values());
    }
}
