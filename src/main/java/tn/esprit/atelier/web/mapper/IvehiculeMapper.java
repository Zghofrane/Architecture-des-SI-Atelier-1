package tn.esprit.atelier.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.web.dto.vehiculeDTO;

@Mapper(componentModel = "spring")
public interface IvehiculeMapper {
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    vehiculeDTO toDto(vehicule vehicule);
}
