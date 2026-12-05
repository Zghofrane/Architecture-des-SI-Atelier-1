package tn.esprit.atelier.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.atelier.domaine.CategorieVehicule;
import tn.esprit.atelier.domaine.StatutVehicule;
import tn.esprit.atelier.domaine.vehicule;
import tn.esprit.atelier.web.dto.NbVehiculesAgenceDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface IVehiculeRepository extends JpaRepository<vehicule, Long> {
    List<vehicule> findByCategorie(CategorieVehicule categorie);

    List<vehicule> findByCategorieAndTarifJournalierBetween(
            CategorieVehicule categorie,
            BigDecimal tarifJournalierAfter,
            BigDecimal tarifJournalierBefore
    );

    List<vehicule> findByMarque(String marque);

    List<vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);

    List<vehicule> findByModeleContainingIgnoreCase(String motCle);

    List<vehicule> findByCategorieIn(List<CategorieVehicule> categories);

    boolean existsByImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<vehicule> findTop3ByOrderByTarifJournalierAsc();

    List<vehicule> findByAgence_IdAgence(Long agenceId);

    List<vehicule> findByAgenceIsNull();

    @Query("SELECT v FROM vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<vehicule> findByVilleAgence(@Param("ville") String ville);

    @Query("SELECT DISTINCT v FROM vehicule v JOIN v.equipments e WHERE e.libelle = :libelle")
    List<vehicule> findByEquipement(@Param("libelle") String libelle);

    @Query("""
           SELECT v FROM vehicule v JOIN v.equipments e
           GROUP BY v
           HAVING COUNT(e) >= :n
           """)
    List<vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);

    @Query("""
           SELECT DISTINCT v FROM vehicule v
           JOIN v.reservations r
           JOIN r.client c
           WHERE c.idClient = :clientId
           """)
    List<vehicule> findReservesParClient(@Param("clientId") Long clientId);

    @Query("SELECT v FROM vehicule v LEFT JOIN v.reservations r WHERE r.idReservation IS NULL")
    List<vehicule> findJamaisReserves();

    @Query("""
           SELECT v FROM vehicule v
           WHERE EXISTS (
               SELECT m.idMaintenance FROM Maintenance m
               WHERE m.vehicule = v
                 AND m.dateDebut <= :date
                 AND m.dateFin >= :date
           )
           """)
    List<vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);

    @Query("""
           SELECT DISTINCT v FROM vehicule v
           LEFT JOIN FETCH v.agence
           LEFT JOIN FETCH v.equipments
           WHERE v.idVehicule = :id
           """)
    Optional<vehicule> findByIdAvecEquipements(@Param("id") Long id);

    @Query("""
           SELECT new tn.esprit.atelier.web.dto.NbVehiculesAgenceDTO(a.nom, COUNT(v))
           FROM Agence a LEFT JOIN a.vehicules v
           GROUP BY a.idAgence, a.nom
           """)
    List<NbVehiculesAgenceDTO> compterParAgence();
}
