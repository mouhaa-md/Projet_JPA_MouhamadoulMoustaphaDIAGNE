package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/** Periode pendant laquelle un employe exerce une fonction dans une boutique. */
@Entity
@Getter
@Setter
@Table(name = "affectation", catalog = "reseau",
        indexes = @Index(name = "idx_affectation_boutique", columnList = "boutique_id, date_fin"))
public class Affectation extends EntiteAuditable {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Fonction fonction;

    @Column(nullable = false)
    private LocalDate dateDebut;

    private LocalDate dateFin;
}
