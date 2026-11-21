package tn.esprit.atelier.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier.domaine.Agence;

import lombok.RequiredArgsConstructor;
import tn.esprit.atelier.service.IagenceService;
@RestController
@RequiredArgsConstructor
@Tag(name = "agenceGhofrane", description = "gestion:agence")
@RequestMapping("agences")
public class AgenceController {


    private final IagenceService iagenceService;


    @Operation(summary = "ajout des agences")
    @PostMapping("add")
    Agence createAgence(@RequestBody Agence agence){
        return iagenceService.createAgence(agence);
    }

    @Operation(summary = "modifier les agences")
    @PutMapping("{idAgence}")
    Agence updateAgence(@PathVariable Long idAgence,@RequestBody Agence agence){
        return iagenceService.updateAgence(idAgence, agence);
    }

    @Operation(summary = "Lister les agence")
    @GetMapping("{idAgence}")
    Agence getAgence(@PathVariable Long idAgence){
        return iagenceService.getAgence(idAgence);
    }


}
