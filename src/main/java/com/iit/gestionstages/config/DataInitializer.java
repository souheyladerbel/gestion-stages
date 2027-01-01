package com.iit.gestionstages.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import com.iit.gestionstages.entity.Administrateur;
import com.iit.gestionstages.entity.Enseignant;
import com.iit.gestionstages.entity.Entreprise;
import com.iit.gestionstages.entity.Etudiant;
import com.iit.gestionstages.entity.Role;
import com.iit.gestionstages.repository.EntrepriseRepository;
import com.iit.gestionstages.repository.RoleRepository;
import com.iit.gestionstages.repository.UtilisateurRepository;

@Component
// Initialisation des donnees uniquement quand app.seed=true (defaut).
// Le conteneur CSR demarre avec APP_SEED=false : il n'initialise pas (evite les doublons en base partagee).
@ConditionalOnProperty(name = "app.seed", havingValue = "true", matchIfMissing = true)
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final EntrepriseRepository entrepriseRepository;

    public DataInitializer(RoleRepository roleRepository,
            UtilisateurRepository utilisateurRepository,
            EntrepriseRepository entrepriseRepository) {
        this.roleRepository = roleRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.entrepriseRepository = entrepriseRepository;
    }

    @Override
    public void run(String... args) {
        // ne rien faire si les donnees existent deja
        if (roleRepository.count() > 0) {
            return;
        }

        // 1) les 3 roles (sans le prefixe ROLE_, ajoute par Spring Security)
        Role rAdmin = roleRepository.save(new Role("ADMIN", "Administrateur pedagogique"));
        Role rEns = roleRepository.save(new Role("ENSEIGNANT", "Enseignant encadrant"));
        Role rEtu = roleRepository.save(new Role("ETUDIANT", "Etudiant stagiaire"));

        // 2) un compte par role (mots de passe en clair pour le TP)
        Administrateur admin = new Administrateur("Admin", "Principal",
                "admin@iit.tn", "admin", "admin");
        admin.getRoles().add(rAdmin);
        utilisateurRepository.save(admin);

        Enseignant prof = new Enseignant("Zayani", "Mohamed",
                "prof@iit.tn", "prof", "prof", "Genie Logiciel", "Maitre-assistant");
        prof.getRoles().add(rEns);
        utilisateurRepository.save(prof);

        Etudiant etudiant = new Etudiant("Derbel", "Souhaila",
                "etudiant@iit.tn", "etudiant", "etudiant", "MAT123", "Licence 3", "Informatique");
        etudiant.getRoles().add(rEtu);
        etudiant.setEncadrant(prof); // l'etudiant est affecte a l'enseignant
        utilisateurRepository.save(etudiant);

        // 3) quelques entreprises d'accueil
        entrepriseRepository.save(new Entreprise("Sofrecom", "Informatique",
                "Tunis", "contact@sofrecom.tn", "71000000"));
        entrepriseRepository.save(new Entreprise("Vermeg", "Finance / IT",
                "Tunis", "contact@vermeg.tn", "71111111"));

        System.out.println(">>> Donnees initiales creees : 3 roles, 3 comptes, 2 entreprises.");
    }
}
