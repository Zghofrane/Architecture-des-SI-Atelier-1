package tn.esprit.atelier.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier.domaine.CategorieVehicule;
import tn.esprit.atelier.domaine.StatutVehicule;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.service.IVehiculeService;
import tn.esprit.atelier.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.atelier.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier.web.dto.VehiculeResponseDTO;
import tn.esprit.atelier.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "Véhicules", description = "Gestion et recherche des véhicules")
@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules (format résumé)")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Consulter un véhicule")
    @GetMapping({"/{id}", "/getdto/{id}"})
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Créer un véhicule")
    @PostMapping({"", "/add"})
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie-statut/{categorie}/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut
    ) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max
    ) {
        return vehiculeService.findByTarifBetween(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return vehiculeService.findByModeleContaining(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @GetMapping("/recherche/immatriculation/{immatriculation}/existe")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/recherche/statut/{statut}/nombre")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> findTop3Cheapest() {
        return vehiculeService.findTop3Cheapest();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgenceId(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findWithoutAgence() {
        return vehiculeService.findWithoutAgence();
    }

    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByAgenceVille(@PathVariable String ville) {
        return vehiculeService.findByAgenceVille(ville);
    }

    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @GetMapping("/equipements/minimum/{n}")
    public List<VehiculeResumeDTO> findWithAtLeastNEquipments(@PathVariable long n) {
        return vehiculeService.findWithAtLeastNEquipments(n);
    }

    @GetMapping("/client/{clientId}/reserves")
    public List<VehiculeResumeDTO> findReservedByClient(@PathVariable Long clientId) {
        return vehiculeService.findReservedByClient(clientId);
    }

    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findNeverReserved() {
        return vehiculeService.findNeverReserved();
    }

    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findInMaintenanceOn(@PathVariable LocalDate date) {
        return vehiculeService.findInMaintenanceOn(date);
    }

    @GetMapping("/agences/compte-vehicules")
    public List<NbVehiculesAgenceDTO> countByAgence() {
        return vehiculeService.countByAgence();
    }

    @PutMapping("/{id}")
    public VehiculeResponseDTO update(@PathVariable Long id, @RequestBody vehicule vehicle) {
        vehiculeService.updateVehicule(id, vehicle);
        return vehiculeService.findById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idVehicule}/{idAgence}")
    public VehiculeResponseDTO assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        vehiculeService.affectagence(idVehicule, idAgence);
        return vehiculeService.findById(idVehicule);
    }

    @PutMapping("/{idVehicule}/equipment/{idEquipment}")
    public VehiculeResponseDTO assignToEquipment(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipment
    ) {
        vehiculeService.affectationEquibment(idVehicule, idEquipment);
        return vehiculeService.findById(idVehicule);
    }

    @PutMapping("/{idVehicule}/agence/unassign")
    public VehiculeResponseDTO unassignAgence(@PathVariable Long idVehicule) {
        vehiculeService.desaffecterAgence(idVehicule);
        return vehiculeService.findById(idVehicule);
    }

    @PutMapping("/{idVehicule}/equipment/{idEquipment}/unassign")
    public VehiculeResponseDTO unassignEquipment(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipment
    ) {
        vehiculeService.desaffecterEquipment(idVehicule, idEquipment);
        return vehiculeService.findById(idVehicule);
    }

    @PostMapping("/add-and-assign/{idAgence}")
    public VehiculeResponseDTO addVehiculeAndAssignToAgence(
            @RequestBody vehicule vehicle,
            @PathVariable Long idAgence
    ) {
        vehicule saved = vehiculeService.addvehiculeandassignToagence(vehicle, idAgence);
        return vehiculeService.findById(saved.getIdVehicule());
    }

    @GetMapping("/listerVehiculeParCategorie/{categorie}")
    public List<VehiculeResumeDTO> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.findByCategories(List.of(categorie));
    }

    @GetMapping("/listerVehiculeParCategorieandtarif/{categorie}/{min}/{max}")
    public List<VehiculeResumeDTO> findByCategorieAndTarif(
            @PathVariable CategorieVehicule categorie,
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max
    ) {
        return vehiculeService.findByCategorieAndTarif(categorie, min, max);
    }
}
