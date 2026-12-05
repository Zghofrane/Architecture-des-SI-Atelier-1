package tn.esprit.atelier.service;

import tn.esprit.atelier.domaine.CategorieVehicule;
import tn.esprit.atelier.domaine.StatutVehicule;
import tn.esprit.atelier.domaine.StatutVehicule;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.atelier.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier.web.dto.VehiculeResponseDTO;
import tn.esprit.atelier.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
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

    List<vehicule> afficherVehiculeParCategorie(CategorieVehicule categorie);

    List<vehicule> affichierVehiculeParCategorieAndTarif(CategorieVehicule categorie, BigDecimal tarifJournalierAfter, BigDecimal tarifJournalierBefore);
    List<VehiculeResumeDTO> findByCategorieAndTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    void alret();
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO getvehiculeDTO(Long idVehicule);

    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    List<VehiculeResumeDTO> findTop3Cheapest();
    List<VehiculeResumeDTO> findByAgenceId(Long agenceId);
    List<VehiculeResumeDTO> findWithoutAgence();
    List<VehiculeResumeDTO> findByAgenceVille(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findWithAtLeastNEquipments(long n);
    List<VehiculeResumeDTO> findReservedByClient(Long clientId);
    List<VehiculeResumeDTO> findNeverReserved();
    List<VehiculeResumeDTO> findInMaintenanceOn(LocalDate date);
    List<NbVehiculesAgenceDTO> countByAgence();
}
