package tn.esprit.atelier.service;

import tn.esprit.atelier.domaine.Agence;
import tn.esprit.atelier.domaine.vehicule;

import java.util.List;

public interface IagenceService {
    Agence createAgence(Agence agence);
    Agence updateAgence(Long idAgence,Agence agence);
    Agence getAgence(Long idAgence);
    public List<Agence> getAllAgence();
}
