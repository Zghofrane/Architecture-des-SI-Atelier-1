package tn.esprit.atelier.service;

import tn.esprit.atelier.domaine.vehicule;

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

}
