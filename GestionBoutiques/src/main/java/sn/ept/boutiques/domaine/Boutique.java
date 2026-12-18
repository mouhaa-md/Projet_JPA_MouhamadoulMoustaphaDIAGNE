package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "boutique", catalog = "reseau")
public class Boutique extends EntiteAuditable {

    @Column(length = 20, nullable = false, unique = true)
    private String code;

    @Column(length = 100, nullable = false)
    private String nom;

    @Column(length = 20)
    private String telephone;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "adresse_id", nullable = false)
    private Adresse adresse;

    private LocalDate dateOuverture;

    @Column(nullable = false)
    private boolean active = true;
}
