package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/** Fiche d'un film, commune a toutes les boutiques. Ni prix ni stock ici. */
@Entity
@Getter
@Setter
@Table(name = "film", catalog = "catalogue",
        indexes = @Index(name = "idx_film_titre", columnList = "titre"))
public class Film extends EntiteAuditable {

    @Column(length = 200, nullable = false)
    private String titre;

    @Column(columnDefinition = "text")
    private String description;

    private Integer anneeSortie;

    private Integer dureeMinutes;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Classification classification;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "langue_id", nullable = false)
    private Langue langue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "langue_originale_id")
    private Langue langueOriginale;

    @ManyToMany
    @JoinTable(name = "film_acteur", catalog = "catalogue",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "acteur_id"))
    private Set<Acteur> acteurs = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "film_categorie", catalog = "catalogue",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "categorie_id"))
    private Set<Categorie> categories = new HashSet<>();
}
