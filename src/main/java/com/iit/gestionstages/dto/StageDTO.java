package com.iit.gestionstages.dto;

import com.iit.gestionstages.entity.Stage;

// Objet de transfert : donnees "plates" d'un stage pour l'API REST / l'interface CSR
public class StageDTO {

    private Long id;
    private String sujet;
    private String etudiant;
    private String entreprise;
    private String encadrant;
    private String statut;
    private String dateDebut;
    private String dateFin;
    private int nbEtapes;

    public StageDTO() {
    }

    // construire le DTO a partir de l'entite Stage
    public static StageDTO from(Stage s) {
        StageDTO d = new StageDTO();
        d.id = s.getId();
        d.sujet = s.getSujet();
        d.statut = s.getStatut() != null ? s.getStatut().name() : null;
        d.dateDebut = s.getDateDebut() != null ? s.getDateDebut().toString() : null;
        d.dateFin = s.getDateFin() != null ? s.getDateFin().toString() : null;
        d.nbEtapes = s.getEtapes() != null ? s.getEtapes().size() : 0;
        if (s.getEtudiant() != null) {
            d.etudiant = s.getEtudiant().getNom() + " " + s.getEtudiant().getPrenom();
            if (s.getEtudiant().getEncadrant() != null) {
                d.encadrant = s.getEtudiant().getEncadrant().getNom() + " "
                        + s.getEtudiant().getEncadrant().getPrenom();
            }
        }
        if (s.getEntreprise() != null) {
            d.entreprise = s.getEntreprise().getNom();
        }
        return d;
    }

    public Long getId() { return id; }
    public String getSujet() { return sujet; }
    public String getEtudiant() { return etudiant; }
    public String getEntreprise() { return entreprise; }
    public String getEncadrant() { return encadrant; }
    public String getStatut() { return statut; }
    public String getDateDebut() { return dateDebut; }
    public String getDateFin() { return dateFin; }
    public int getNbEtapes() { return nbEtapes; }
}
