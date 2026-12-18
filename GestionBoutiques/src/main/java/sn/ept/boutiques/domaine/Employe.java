package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "employe", catalog = "reseau")
public class Employe extends EntiteAuditable {

    @Column(length = 20, nullable = false, unique = true)
    private String matricule;

    @Column(length = 60, nullable = false)
    private String prenom;

    @Column(length = 60, nullable = false)
    private String nom;

    @Column(length = 120, nullable = false, unique = true)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adresse_id")
    private Adresse adresse;

    @Column(nullable = false)
    private boolean actif = true;
}
