package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "location", catalog = "exploitation",
        indexes = {@Index(name = "idx_location_client", columnList = "client_id, date_retour"),
                @Index(name = "idx_location_boutique_date", columnList = "boutique_id, date_location")})
public class Location extends EntiteAuditable {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false)
    private Exemplaire exemplaire;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "boutique_retour_id")
    private Boutique boutiqueRetour;

    @Column(nullable = false)
    private LocalDateTime dateLocation;

    @Column(nullable = false)
    private LocalDateTime dateRetourPrevue;

    private LocalDateTime dateRetour;

    /** Montants figes au moment de l'operation. */
    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal montant;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal penaliteJour;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal penalite = BigDecimal.ZERO;
}
