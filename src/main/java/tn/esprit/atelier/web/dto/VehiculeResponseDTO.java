package tn.esprit.atelier.web.dto;

import tn.esprit.atelier.domaine.CategorieVehicule;
import tn.esprit.atelier.domaine.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String agenceNom,
        List<String> equipements
) { }
