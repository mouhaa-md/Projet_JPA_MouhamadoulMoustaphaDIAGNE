package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Prix d'un film dans une boutique pour une periode donnee. */
@Entity
@Getter
@Setter
@Table(name = "tarif", catalog = "exploitation",
        uniqueConstraints = @UniqueConstraint(name = "uk_tarif_periode", columnNames = {"boutique_id", "film_id", "date_debut"}))
public class Tarif extends EntiteAuditable {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal prixLocationJour;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal prixVente;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal penaliteJour;

    @Column(nullable = false)
    private int dureeLocationJours;

    @Column(nullable = false)
    private LocalDate dateDebut;

    private LocalDate dateFin;
}
