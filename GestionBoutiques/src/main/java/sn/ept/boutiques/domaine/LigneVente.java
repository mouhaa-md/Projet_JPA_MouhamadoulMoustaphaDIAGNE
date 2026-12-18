package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "ligne_vente", catalog = "exploitation")
public class LigneVente extends EntiteAuditable {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vente_id", nullable = false)
    private Vente vente;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false, unique = true)
    private Exemplaire exemplaire;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal prixUnitaire;
}
