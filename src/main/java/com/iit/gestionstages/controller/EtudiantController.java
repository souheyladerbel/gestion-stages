package com.iit.gestionstages.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.iit.gestionstages.entity.EtapeProgression;
import com.iit.gestionstages.entity.Etudiant;
import com.iit.gestionstages.entity.Livrable;
import com.iit.gestionstages.entity.Stage;
import com.iit.gestionstages.service.EtapeProgressionService;
import com.iit.gestionstages.service.EtudiantService;
import com.iit.gestionstages.service.LivrableService;

@Controller
@RequestMapping("/etudiant")
public class EtudiantController {

    private final EtudiantService etudiantService;
    private final EtapeProgressionService etapeService;
    private final LivrableService livrableService;

    public EtudiantController(EtudiantService etudiantService, EtapeProgressionService etapeService,
            LivrableService livrableService) {
        this.etudiantService = etudiantService;
        this.etapeService = etapeService;
        this.livrableService = livrableService;
    }

    // tableau de bord : les informations de son stage
    @GetMapping
    public String dashboard(Model model, Authentication auth) {
        Etudiant etudiant = etudiantService.findByUsername(auth.getName());
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("stage", etudiant != null ? etudiant.getStage() : null);
        model.addAttribute("etape", new EtapeProgression());
        model.addAttribute("livrable", new Livrable());
        return "etudiant/dashboard";
    }

    // declarer une etape d'avancement
    @PostMapping("/etapes")
    public String declarerEtape(@ModelAttribute EtapeProgression etape, Authentication auth) {
        Stage stage = stageDe(auth);
        if (stage != null) {
            etapeService.ajouterEtape(stage.getId(), etape);
        }
        return "redirect:/etudiant";
    }

    // deposer un livrable
    @PostMapping("/livrables")
    public String deposerLivrable(@ModelAttribute Livrable livrable, Authentication auth) {
        Stage stage = stageDe(auth);
        if (stage != null) {
            livrableService.deposer(stage.getId(), livrable);
        }
        return "redirect:/etudiant";
    }

    // le stage de l'etudiant connecte
    private Stage stageDe(Authentication auth) {
        Etudiant etudiant = etudiantService.findByUsername(auth.getName());
        return etudiant != null ? etudiant.getStage() : null;
    }
}
