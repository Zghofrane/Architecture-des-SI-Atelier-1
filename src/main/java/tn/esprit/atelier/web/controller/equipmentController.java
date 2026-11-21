package tn.esprit.atelier.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier.domaine.equipment;

import lombok.RequiredArgsConstructor;
import tn.esprit.atelier.service.iEquipmentService;
@RestController
@RequiredArgsConstructor
@Tag(name = "equipmentGhofrane", description = "gestion:equipment")
@RequestMapping("equipments")
public class equipmentController {


    private final iEquipmentService iEquipmentService;


    @Operation(summary = "ajout des equipments")
    @PostMapping("add")
    equipment createEquipment(@RequestBody equipment equipment){
        return iEquipmentService.createEquipment(equipment);
    }

    @Operation(summary = "modifier les equipments")
    @PutMapping("{idEquipment}")
    equipment updateequipment(@PathVariable Long idEquipment,@RequestBody equipment equipment){
        return iEquipmentService.updateEquipment(idEquipment, equipment);
    }

    @Operation(summary = "Lister les equipment")
    @GetMapping("{idEquipment}")
    equipment getequipment(@PathVariable Long idEquipment){
        return iEquipmentService.getEquipment(idEquipment);
    }

}
