package tn.esprit.atelier.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import tn.esprit.atelier.domaine.Agence;

public interface IagenceRepository extends JpaRepository<Agence,Long> {

}
