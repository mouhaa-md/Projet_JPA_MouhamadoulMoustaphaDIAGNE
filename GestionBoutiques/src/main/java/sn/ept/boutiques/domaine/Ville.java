package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "ville", catalog = "referentiel",
        uniqueConstraints = @UniqueConstraint(name = "uk_ville_pays_nom", columnNames = {"pays_id", "nom"}))
public class Ville extends EntiteAuditable {

    @Column(length = 80, nullable = false)
    private String nom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pays_id", nullable = false)
    private Pays pays;
}
