package com.iit.gestionstages.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.entity.Role;
import com.iit.gestionstages.repository.RoleRepository;
import com.iit.gestionstages.service.EnseignantService;

@Controller
@RequestMapping("/admin/enseignants")
public class AdminEnseignantController {

    private final EnseignantService enseignantService;
    private final RoleRepository roleRepository;

    public AdminEnseignantController(EnseignantService enseignantService, RoleRepository roleRepository) {
        this.enseignantService = enseignantService;
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/enseignants/list";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("enseignant", new Enseignant());
        return "admin/enseignants/form";
    }

    @GetMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("enseignant", enseignantService.findById(id));
        return "admin/enseignants/form";
    }

    @PostMapping
    public String enregistrer(@ModelAttribute Enseignant form) {
        Enseignant enseignant;
        if (form.getId() != null) {
            // modification : recharger l'enseignant existant (conserve role et etudiants)
            enseignant = enseignantService.findById(form.getId());
        } else {
            // ajout : nouvel enseignant avec le role ENSEIGNANT
            enseignant = new Enseignant();
            Role r = roleRepository.findById("ENSEIGNANT").orElse(null);
            if (r != null) {
                enseignant.getRoles().add(r);
            }
        }
        // ne mettre a jour que les champs du formulaire
        enseignant.setNom(form.getNom());
        enseignant.setPrenom(form.getPrenom());
        enseignant.setEmail(form.getEmail());
        enseignant.setSpecialite(form.getSpecialite());
        enseignant.setGrade(form.getGrade());
        enseignant.setUsername(form.getUsername());
        enseignant.setPassword(form.getPassword());
        enseignantService.save(enseignant);
        return "redirect:/admin/enseignants";
    }

    @GetMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id) {
        enseignantService.deleteById(id);
        return "redirect:/admin/enseignants";
    }
}
