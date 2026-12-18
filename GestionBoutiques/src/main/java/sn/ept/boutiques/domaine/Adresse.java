package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "adresse", catalog = "referentiel")
public class Adresse extends EntiteAuditable {

    @Column(length = 120, nullable = false)
    private String ligne1;

    @Column(length = 120)
    private String ligne2;

    @Column(length = 12)
    private String codePostal;

    private Double latitude;

    private Double longitude;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ville_id", nullable = false)
    private Ville ville;
}
