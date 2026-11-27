package tn.esprit.atelier.service.implimentation;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier.domaine.Agence;
import tn.esprit.atelier.domaine.equipment;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.repository.IVehiculeRepository;
import tn.esprit.atelier.repository.IagenceRepository;
import tn.esprit.atelier.repository.iEquipmentRepository;
import tn.esprit.atelier.service.IVehiculeService;

import java.util.List;
@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {
    private final IVehiculeRepository iVehiculeRepository; //viculerepo est une bean de java
    private final IagenceRepository iagenceRepository;
    private final iEquipmentRepository iEquipmentRepository;

    @Override
    public vehicule addVehicule(vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule getVehicule(Long idVehicule) {
        return iVehiculeRepository.findById(idVehicule).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
        // return iVehiculeRepository.findById(idVehicule).get() easy method to translate the type of id from optionale(retunr of findbyid) to an object
    }

    @Override
    public vehicule updateVehicule(Long id ,vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long idVehicule) {
        iVehiculeRepository.deleteById(idVehicule);
    }

    @Override
    public List<vehicule> getAll() {
        return iVehiculeRepository.findAll();
    }

    @Override
    public vehicule affectagence(Long idVehicule , Long idAgence){
        vehicule vehicule=getVehicule(idVehicule);
        Agence agence=iagenceRepository.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("agence not found"));
        //affectation agence a vehicule
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule affectationEquibment(Long idVehicule, Long idEquibment) {
        vehicule vehicule=getVehicule(idVehicule);
        equipment equipment=iEquipmentRepository.findById(idEquibment).orElseThrow(()-> new EntityNotFoundException("equipment not found"));
        //affectation equipment a vehicule
        vehicule.getEquipments().add(equipment);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule desaffecterAgence(Long idVehicule) {
        vehicule vehicule = getVehicule(idVehicule);
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule desaffecterEquipment(Long idVehicule, Long idEquipment) {
        vehicule vehicule = getVehicule(idVehicule);
        equipment equipment = iEquipmentRepository.findById(idEquipment)
                .orElseThrow(() -> new EntityNotFoundException("equipment not found"));
        vehicule.getEquipments().remove(equipment);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule addvehiculeandassignToagence(vehicule vehicule, Long idAgence) {
        Agence agence = iagenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(agence);
        iVehiculeRepository.save(vehicule);
        return null;
    }




}
