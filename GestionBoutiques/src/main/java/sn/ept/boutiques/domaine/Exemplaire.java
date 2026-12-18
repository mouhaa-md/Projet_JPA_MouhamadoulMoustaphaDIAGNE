package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** DVD physique, present dans une seule boutique a la fois. */
@Entity
@Getter
@Setter
@Table(name = "exemplaire", catalog = "exploitation",
        indexes = @Index(name = "idx_exemplaire_stock", columnList = "boutique_id, film_id, statut"))
public class Exemplaire extends EntiteAuditable {

    @Column(length = 40, nullable = false, unique = true)
    private String codeBarre;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_usage", nullable = false, length = 20)
    private UsageExemplaire usage;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutExemplaire statut;
}
