package tn.esprit.atelier.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.atelier.domaine.vehicule;
@Repository
public interface IVehiculeRepository extends JpaRepository<vehicule,Long> {
    //PagingAndSortingRepository interface crud & filtrage(recherche et tri)
    //CrudRepository crud only
    //jparepo crud & filtrage + syncronization avec la base de donne

}
