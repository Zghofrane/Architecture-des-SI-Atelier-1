package tn.esprit.atelier.domaine;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder

public class equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEquibment;
    private String libelle;
    @ManyToMany(mappedBy = "equipments")
    Set<vehicule> vehicules;
}
