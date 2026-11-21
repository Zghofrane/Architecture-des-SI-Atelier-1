package tn.esprit.atelier.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.atelier.domaine.equipment;

public interface iEquipmentRepository extends JpaRepository<equipment,Long> {
}
