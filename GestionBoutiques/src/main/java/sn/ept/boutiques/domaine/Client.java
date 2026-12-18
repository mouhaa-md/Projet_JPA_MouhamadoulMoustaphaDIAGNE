package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** Client du reseau : il peut louer et acheter dans toutes les boutiques. */
@Entity
@Getter
@Setter
@Table(name = "client", catalog = "clientele",
        indexes = @Index(name = "idx_client_nom", columnList = "nom, prenom"))
public class Client extends EntiteAuditable {

    @Column(length = 30, nullable = false, unique = true)
    private String numeroCarte;

    @Column(length = 60, nullable = false)
    private String prenom;

    @Column(length = 60, nullable = false)
    private String nom;

    @Column(length = 120, unique = true)
    private String email;

    @Column(length = 20)
    private String telephone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adresse_id")
    private Adresse adresse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "boutique_inscription_id")
    private Boutique boutiqueInscription;

    @Column(nullable = false)
    private boolean actif = true;
}
