package tn.esprit.atelier.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier.domaine.CategorieVehicule;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.service.IVehiculeService;
import lombok.RequiredArgsConstructor;
import tn.esprit.atelier.web.dto.vehiculeDTO;

import java.math.BigDecimal;
import java.util.List;
@Tag(name="vehiculeGhofrane",description="gestion:vehicule")


@RestController
@RequiredArgsConstructor

@RequestMapping("vehicules")
public class VehiculeController {
    private final IVehiculeService iVehiculeService;
    @Operation(summary ="ajouter des voiture")
    @PostMapping("add")
    vehicule createVehicule(@RequestBody vehicule vehicule){
        return iVehiculeService.addVehicule(vehicule);
    }
    @Operation(summary ="lister les voiture")
    @GetMapping("{idVehicule}")
    vehicule getVehicule(@PathVariable Long idVehicule){
        return iVehiculeService.getVehicule(idVehicule);
    }
    @Operation(summary ="mise a jour des voiture")
    @PutMapping("{id}")
    vehicule updateVehicule(Long id ,@RequestBody vehicule vehicule){return iVehiculeService.updateVehicule(id, vehicule);}
    @Operation(summary =" supprimer des voiture")
    @DeleteMapping("{id}")
void supprimerVehcule(@PathVariable Long id){iVehiculeService.deleteVehicule(id);}
    @Operation(summary ="lister tous les voiture")
    @GetMapping
    List<vehicule> afficheAll(){return iVehiculeService.getAll();}
    @PutMapping("{idVehicule}/{idAgence}")
    vehicule assignToagence(@PathVariable Long idVehicule, @PathVariable Long idAgence)
    {
    return iVehiculeService.affectagence(idVehicule,idAgence);
    }

    @PutMapping("{idVehicule}/equipment/{idEquipment}")
    vehicule assignToequibment(@PathVariable Long idVehicule, @PathVariable Long idEquipment)
    {
        return iVehiculeService.affectationEquibment(idVehicule,idEquipment);
    }

    @PutMapping("{idVehicule}/agence/unassign")
    vehicule unassignAgence(@PathVariable Long idVehicule) {
        return iVehiculeService.desaffecterAgence(idVehicule);
    }

    @PutMapping("{idVehicule}/equipment/{idEquipment}/unassign")
    vehicule unassignEquipment(@PathVariable Long idVehicule, @PathVariable Long idEquipment) {
        return iVehiculeService.desaffecterEquipment(idVehicule, idEquipment);
    }
    @PostMapping ("add-and-assign/{idAgence}")
    vehicule addVehiculeAndAssignToAgence(@RequestBody vehicule vehicule, @PathVariable Long idAgence) {
        return iVehiculeService.addvehiculeandassignToagence(vehicule, idAgence);
    }
    @GetMapping("/getdto/{idVehicule}")
    vehiculeDTO getVehiculeDTO(@PathVariable Long idVehicule) {
        return iVehiculeService.getvehiculeDTO(idVehicule);
    }
    @GetMapping("/listerVehiculeParCategorie/{categorie}")
            List<vehicule>listerVehiculeParCategorie(@PathVariable CategorieVehicule categorie)
    {return iVehiculeService.afficherVehiculeParCategorie(categorie);
    }
    @GetMapping("/listerVehiculeParCategorieandtarif/{categorie,tarifJournalierAfter,tarifJournalierBefore}")
    List<vehicule> affichierVehiculeParCategorieAndTarif(@PathVariable CategorieVehicule categorie,@PathVariable BigDecimal tarifJournalierAfter,@PathVariable BigDecimal tarifJournalierBefore){
        return iVehiculeService.affichierVehiculeParCategorieAndTarif(categorie,tarifJournalierAfter,tarifJournalierBefore);
    }
}


