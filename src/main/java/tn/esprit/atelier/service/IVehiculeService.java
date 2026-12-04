package tn.esprit.atelier.service;

import tn.esprit.atelier.domaine.CategorieVehicule;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.web.dto.vehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
     vehicule addVehicule(vehicule vehicule);
    vehicule getVehicule(Long idVehicule);
    vehicule updateVehicule(Long id,vehicule vehicule);
    void deleteVehicule(Long idVehicule);
    List<vehicule> getAll();
    vehicule affectagence(Long idVehicule , Long idAgence);
    vehicule affectationEquibment(Long idVehicule, Long idEquibment);
    vehicule desaffecterAgence(Long idVehicule);
    vehicule desaffecterEquipment(Long idVehicule, Long idEquipment);
   vehicule addvehiculeandassignToagence(vehicule vehicule, Long idAgence);
    //vehiculeDTO TOdto(vehicule vehicule);
    vehiculeDTO getvehiculeDTO(Long idVehicule);
    List<vehicule> afficherVehiculeParCategorie(CategorieVehicule categorie);

    List<vehicule> affichierVehiculeParCategorieAndTarif(CategorieVehicule categorie, BigDecimal tarifJournalierAfter, BigDecimal tarifJournalierBefore);
}
