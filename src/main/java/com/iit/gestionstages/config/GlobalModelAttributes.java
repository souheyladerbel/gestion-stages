package com.iit.gestionstages.config;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

// Ajoute le nom d'utilisateur et le role courant a TOUTES les pages (pour le menu)
@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("username")
    public String username(Authentication authentication) {
        return authentication != null ? authentication.getName() : null;
    }

    // renvoie "ADMIN", "ENSEIGNANT" ou "ETUDIANT" selon le role de l'utilisateur
    @ModelAttribute("role")
    public String role(Authentication authentication) {
        if (authentication == null) {
            return null;
        }
        for (GrantedAuthority a : authentication.getAuthorities()) {
            String auth = a.getAuthority();
            if (auth.equals("ROLE_ADMIN")) return "ADMIN";
            if (auth.equals("ROLE_ENSEIGNANT")) return "ENSEIGNANT";
            if (auth.equals("ROLE_ETUDIANT")) return "ETUDIANT";
        }
        return null;
    }
}
