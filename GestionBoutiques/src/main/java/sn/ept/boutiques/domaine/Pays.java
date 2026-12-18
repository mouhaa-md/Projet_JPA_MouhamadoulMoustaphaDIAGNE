package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** Pays, avec le code ISO et la devise utilisee pour les prix. */
@Entity
@Getter
@Setter
@Table(name = "pays", catalog = "referentiel")
public class Pays extends EntiteAuditable {

    @Column(length = 2, nullable = false, unique = true)
    private String code;

    @Column(length = 80, nullable = false)
    private String nom;

    @Column(length = 3, nullable = false)
    private String devise;
}
