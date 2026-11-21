package tn.esprit.atelier.service.implimentation;

import lombok.RequiredArgsConstructor;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import tn.esprit.atelier.domaine.equipment;
import tn.esprit.atelier.repository.iEquipmentRepository;
import tn.esprit.atelier.service.iEquipmentService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class equipmentService implements iEquipmentService {

    private final iEquipmentRepository iEquipmentRepository;
    @Override
    public equipment createEquipment(equipment equipment) {
        return iEquipmentRepository.save(equipment);
    }


    @Override
    public void deleteEquipment(Long idEquipment) {
        iEquipmentRepository.deleteById(idEquipment);
    }
    @Override
    public equipment updateEquipment(Long idEquipment, equipment equipment){
        equipment.setIdEquibment(idEquipment);
        return iEquipmentRepository.save(equipment);
    }
    @Override
    public equipment getEquipment(Long idEquipment){
        return iEquipmentRepository.findById(idEquipment)
                .orElseThrow(() -> new EntityNotFoundException("equipment not found"));
    }


    @Override
    public List<equipment> getAll() {
        return iEquipmentRepository.findAll();
    }


}
