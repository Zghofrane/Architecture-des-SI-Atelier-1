package tn.esprit.atelier.service.implimentation;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.atelier.domaine.Agence;
import tn.esprit.atelier.domaine.CategorieVehicule;
import tn.esprit.atelier.domaine.StatutVehicule;
import tn.esprit.atelier.domaine.equipment;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.repository.IVehiculeRepository;
import tn.esprit.atelier.repository.IagenceRepository;
import tn.esprit.atelier.repository.iEquipmentRepository;
import tn.esprit.atelier.service.IVehiculeService;
import tn.esprit.atelier.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.atelier.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier.web.dto.VehiculeResponseDTO;
import tn.esprit.atelier.web.dto.VehiculeResumeDTO;
import tn.esprit.atelier.web.exception.DuplicateImmatriculationException;
import tn.esprit.atelier.web.exception.ResourceNotFoundException;
import tn.esprit.atelier.web.mapper.IvehiculeMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {
    private final IVehiculeRepository iVehiculeRepository; //viculerepo est une bean de java
    private final IagenceRepository iagenceRepository;
    private final iEquipmentRepository iEquipmentRepository;
private final IvehiculeMapper iVehiculeMapper;
    @Override
    public vehicule addVehicule(vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }
// @Transactional(readOnly = true)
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
    @Transactional
    @Override
    public vehicule addvehiculeandassignToagence(vehicule vehicule, Long idAgence) {
        Agence agence = iagenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    /*@Override
    public vehiculeDTO TOdto(vehicule vehicule) {
        vehiculeDTO dto = new vehiculeDTO();
        dto.setMarque(vehicule.getMarque());
        dto.setModele(vehicule.getModele());
        dto.setImmatriculation(vehicule.getImmatriculation());
        return dto;
    }*/


    @Override
    public List<vehicule> afficherVehiculeParCategorie(CategorieVehicule categorie)
    {
        return iVehiculeRepository.findByCategorie(categorie);
    }
    @Override
    public List<vehicule> affichierVehiculeParCategorieAndTarif(CategorieVehicule categorie, BigDecimal tarifJournalierAfter, BigDecimal tarifJournalierBefore){
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie,tarifJournalierAfter,tarifJournalierBefore);
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByCategorieAndTarif(
            CategorieVehicule categorie,
            BigDecimal min,
            BigDecimal max
    ) {
        return toResumeDtos(iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max));
    }

    @Scheduled(cron = "0 0 8 2 * 1") // Exécute la méthode tous les lundis à 8h00 le 2 de chaque mois
    @Scheduled(fixedDelay= 10000) // Exécute la méthode toutes les 60 secondes (60000 millisecondes)
    @Override
    public void alret() {
        log.info("Alert:");

    }
    @Transactional(readOnly = true)
    @Override
    public VehiculeResponseDTO findById(Long id) {
        vehicule vehicle = iVehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable : " + id));
        return iVehiculeMapper.toDto(vehicle);
    }
    @Transactional(readOnly = true)
    @Override
    public VehiculeResponseDTO getvehiculeDTO(Long idVehicule) {
        vehicule vehicle = iVehiculeRepository.findByIdAvecEquipements(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable : " + idVehicule));
        return iVehiculeMapper.toDto(vehicle);
    }
    @Transactional
    @Override
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        if (iVehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new DuplicateImmatriculationException(
                    "Un véhicule utilise déjà l'immatriculation " + dto.immatriculation()
            );
        }
        vehicule vehicle = iVehiculeMapper.toEntity(dto);
        Agence agence = iagenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable : " + dto.agenceId()));
        vehicle.setAgence(agence);
        return iVehiculeMapper.toDto(iVehiculeRepository.save(vehicle));
    }
    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findAll() {
        return iVehiculeMapper.toResumeDtoList(iVehiculeRepository.findAll());
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return toResumeDtos(iVehiculeRepository.findByMarque(marque));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return toResumeDtos(iVehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Transactional(readOnly = true)
    @Override
    public boolean existsByImmatriculation(String immatriculation) {
        return iVehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Transactional(readOnly = true)
    @Override
    public long countByStatut(StatutVehicule statut) {
        return iVehiculeRepository.countByStatut(statut);
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max) {
        return toResumeDtos(iVehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByModeleContaining(String motCle) {
        return toResumeDtos(iVehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories) {
        return toResumeDtos(iVehiculeRepository.findByCategorieIn(categories));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findTop3Cheapest() {
        return toResumeDtos(iVehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByAgenceId(Long agenceId) {
        return toResumeDtos(iVehiculeRepository.findByAgence_IdAgence(agenceId));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findWithoutAgence() {
        return toResumeDtos(iVehiculeRepository.findByAgenceIsNull());
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByAgenceVille(String ville) {
        return toResumeDtos(iVehiculeRepository.findByVilleAgence(ville));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {
        return toResumeDtos(iVehiculeRepository.findByEquipement(libelle));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findWithAtLeastNEquipments(long n) {
        return toResumeDtos(iVehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findReservedByClient(Long clientId) {
        return toResumeDtos(iVehiculeRepository.findReservesParClient(clientId));
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findNeverReserved() {
        return toResumeDtos(iVehiculeRepository.findJamaisReserves());
    }

    @Transactional(readOnly = true)
    @Override
    public List<VehiculeResumeDTO> findInMaintenanceOn(LocalDate date) {
        return toResumeDtos(iVehiculeRepository.findEnMaintenanceLe(date));
    }

    @Transactional(readOnly = true)
    @Override
    public List<NbVehiculesAgenceDTO> countByAgence() {
        return iVehiculeRepository.compterParAgence();
    }

    private List<VehiculeResumeDTO> toResumeDtos(List<vehicule> vehicles) {
        return iVehiculeMapper.toResumeDtoList(vehicles);
    }


}
