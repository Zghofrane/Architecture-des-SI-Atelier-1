package tn.esprit.atelier.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.BeanMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapping;
import tn.esprit.atelier.domaine.equipment;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier.web.dto.VehiculeResponseDTO;
import tn.esprit.atelier.web.dto.VehiculeResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IvehiculeMapper {
    // 1. Entité -> DTO détaillé
    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "agence.nom", target = "agenceNom")
    @Mapping(source = "equipments", target = "equipements")
    VehiculeResponseDTO toDto(vehicule vehicule);
    // 2. Entité -> DTO résu
    @Mapping(source = "idVehicule", target = "id")
    VehiculeResumeDTO toResumeDto(vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<vehicule> vehicules);
// 3. DTO -> Entité
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipments", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @BeanMapping(builder = @Builder(disableBuilder = true), ignoreUnmappedSourceProperties = "agenceId")
    vehicule toEntity(VehiculeRequestDTO dto);
    // 4. Conversion d'un élément de la collection d'équipements
    default String toLibelle(equipment equipement) {
        return equipement.getLibelle();
    }
}
