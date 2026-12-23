package com.iit.gestionstages.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.iit.gestionstages.entity.Etudiant;
import com.iit.gestionstages.entity.Role;
import com.iit.gestionstages.repository.RoleRepository;
import com.iit.gestionstages.service.EnseignantService;
import com.iit.gestionstages.service.EntrepriseService;
import com.iit.gestionstages.service.EtudiantService;
import com.iit.gestionstages.service.StageService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final EtudiantService etudiantService;
    private final EnseignantService enseignantService;
    private final EntrepriseService entrepriseService;
    private final StageService stageService;
    private final RoleRepository roleRepository;

    public AdminController(EtudiantService etudiantService, EnseignantService enseignantService,
            EntrepriseService entrepriseService, StageService stageService,
            RoleRepository roleRepository) {
        this.etudiantService = etudiantService;
        this.enseignantService = enseignantService;
        this.entrepriseService = entrepriseService;
        this.stageService = stageService;
        this.roleRepository = roleRepository;
    }

    // ---- Tableau de bord ----
    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("nbEtudiants", etudiantService.findAll().size());
        model.addAttribute("nbEnseignants", enseignantService.findAll().size());
        model.addAttribute("nbEntreprises", entrepriseService.findAll().size());
        model.addAttribute("stats", stageService.getStatistiques());
        return "admin/dashboard";
    }

    // ---- Interface CSR : la page charge les donnees en JavaScript (fetch) ----
    @GetMapping("/statistiques")
    public String statistiquesCsr() {
        return "admin/statistiques";
    }

    // ---- Liste des etudiants ----
    @GetMapping("/etudiants")
    public String listeEtudiants(Model model) {
        model.addAttribute("etudiants", etudiantService.findAll());
        return "admin/etudiants/list";
    }

    // ---- Formulaire d'ajout ----
    @GetMapping("/etudiants/nouveau")
    public String nouveauEtudiant(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        return "admin/etudiants/form";
    }

    // ---- Formulaire de modification ----
    @GetMapping("/etudiants/{id}/modifier")
    public String modifierEtudiant(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantService.findById(id));
        return "admin/etudiants/form";
    }

    // ---- Enregistrer (ajout ou modification) ----
    @PostMapping("/etudiants")
    public String enregistrerEtudiant(@ModelAttribute Etudiant form) {
        Etudiant etudiant;
        if (form.getId() != null) {
            // modification : recharger l'etudiant existant (conserve role, encadrant, stage)
            etudiant = etudiantService.findById(form.getId());
        } else {
            // ajout : nouvel etudiant avec le role ETUDIANT
            etudiant = new Etudiant();
            Role r = roleRepository.findById("ETUDIANT").orElse(null);
            if (r != null) {
                etudiant.getRoles().add(r);
            }
        }
        // ne mettre a jour que les champs du formulaire
        etudiant.setNom(form.getNom());
        etudiant.setPrenom(form.getPrenom());
        etudiant.setEmail(form.getEmail());
        etudiant.setMatricule(form.getMatricule());
        etudiant.setNiveau(form.getNiveau());
        etudiant.setFiliere(form.getFiliere());
        etudiant.setUsername(form.getUsername());
        etudiant.setPassword(form.getPassword());
        etudiantService.save(etudiant);
        return "redirect:/admin/etudiants";
    }

    // ---- Supprimer ----
    @GetMapping("/etudiants/{id}/supprimer")
    public String supprimerEtudiant(@PathVariable Long id) {
        etudiantService.deleteById(id);
        return "redirect:/admin/etudiants";
    }

    // ---- Affecter un encadrant : afficher le formulaire ----
    @GetMapping("/etudiants/{id}/affecter")
    public String formAffecter(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantService.findById(id));
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/etudiants/affecter";
    }

    // ---- Affecter un encadrant : enregistrer ----
    @PostMapping("/etudiants/{id}/affecter")
    public String affecter(@PathVariable Long id, @RequestParam Long enseignantId) {
        etudiantService.affecterEncadrant(id, enseignantId);
        return "redirect:/admin/etudiants";
    }
}
