package tn.esprit.atelier.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.atelier.domaine.CategorieVehicule;
import tn.esprit.atelier.domaine.vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface IVehiculeRepository extends JpaRepository<vehicule,Long> {
    //PagingAndSortingRepository interface crud & filtrage(recherche et tri)
    //CrudRepository crud only
    //jparepo crud & filtrage + syncronization avec la base de donne
    List<vehicule> findByCategorie(CategorieVehicule categorie);

    List<vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal tarifJournalierAfter, BigDecimal tarifJournalierBefore);

}
