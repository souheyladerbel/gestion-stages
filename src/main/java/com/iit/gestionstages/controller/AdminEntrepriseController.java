package com.iit.gestionstages.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.iit.gestionstages.entity.Entreprise;
import com.iit.gestionstages.service.EntrepriseService;

@Controller
@RequestMapping("/admin/entreprises")
public class AdminEntrepriseController {

    private final EntrepriseService entrepriseService;

    public AdminEntrepriseController(EntrepriseService entrepriseService) {
        this.entrepriseService = entrepriseService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("entreprises", entrepriseService.findAll());
        return "admin/entreprises/list";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("entreprise", new Entreprise());
        return "admin/entreprises/form";
    }

    @GetMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("entreprise", entrepriseService.findById(id));
        return "admin/entreprises/form";
    }

    @PostMapping
    public String enregistrer(@ModelAttribute Entreprise entreprise) {
        entrepriseService.save(entreprise);
        return "redirect:/admin/entreprises";
    }

    @GetMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id) {
        entrepriseService.deleteById(id);
        return "redirect:/admin/entreprises";
    }
}
