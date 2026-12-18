package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "acteur", catalog = "catalogue",
        indexes = @Index(name = "idx_acteur_nom", columnList = "nom, prenom"))
public class Acteur extends EntiteAuditable {

    @Column(length = 60, nullable = false)
    private String prenom;

    @Column(length = 60, nullable = false)
    private String nom;
}
