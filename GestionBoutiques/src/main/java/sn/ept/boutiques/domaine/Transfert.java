package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/** Deplacement d'un exemplaire entre deux boutiques. */
@Entity
@Getter
@Setter
@Table(name = "transfert", catalog = "exploitation")
public class Transfert extends EntiteAuditable {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false)
    private Exemplaire exemplaire;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_source_id", nullable = false)
    private Boutique boutiqueSource;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_destination_id", nullable = false)
    private Boutique boutiqueDestination;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutTransfert statut;

    @Column(nullable = false)
    private LocalDateTime dateEnvoi;

    private LocalDateTime dateReception;
}
