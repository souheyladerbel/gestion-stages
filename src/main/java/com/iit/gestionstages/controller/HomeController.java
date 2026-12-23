package com.iit.gestionstages.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Page de connexion personnalisee
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Apres connexion, rediriger chaque utilisateur vers son tableau de bord
    @GetMapping("/")
    public String accueil(Authentication authentication) {
        if (authentication != null) {
            for (GrantedAuthority a : authentication.getAuthorities()) {
                switch (a.getAuthority()) {
                    case "ROLE_ADMIN":      return "redirect:/admin";
                    case "ROLE_ENSEIGNANT": return "redirect:/enseignant";
                    case "ROLE_ETUDIANT":   return "redirect:/etudiant";
                    default: break;
                }
            }
        }
        return "redirect:/login";
    }
}
