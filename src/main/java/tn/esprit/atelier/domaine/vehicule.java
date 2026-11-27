package tn.esprit.atelier.domaine;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder


public class vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;
    //@Column(nullable = false, unique = true, length = 20)
    private String immatriculation;
    //@Column(nullable = false, length = 50)
    private String marque;
   // @Column(nullable = false, length = 50)
    private String modele;
    @Enumerated(EnumType.STRING)
   // @Column(nullable = false, length = 20)
    private CategorieVehicule categorie;
   // @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal tarifJournalier;
   @Enumerated(EnumType.STRING)
   // @Column(nullable = false, length = 20)
    private StatutVehicule statut;

    @ManyToOne
    Agence  agence;
    @ManyToMany(cascade = CascadeType.ALL)
    Set<equipment> equipments=new HashSet<>();

    @OneToMany(mappedBy = "vehicule")
    List<reservation> reservations;



    /*@OneToMany
    {
        List<Maintenance> maintenances;
    }*/
        //unidirectioinelle donc veichule can not see the maintenance
        //one to many ->table association (unidirectionelle) many to many ->table assocition le rest cle etrangere
        //ili 3ando il many howa il parent
}
