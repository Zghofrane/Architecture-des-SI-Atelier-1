package tn.esprit.atelier.service;

import tn.esprit.atelier.domaine.equipment;
import tn.esprit.atelier.domaine.vehicule;

import java.util.List;

public interface iEquipmentService {
     equipment createEquipment(equipment equipment);
     equipment updateEquipment(Long idEquipment,equipment equipment);
     equipment getEquipment(Long idEquipment);
     void deleteEquipment(Long idEquipment);
    List<equipment> getAll();

}
