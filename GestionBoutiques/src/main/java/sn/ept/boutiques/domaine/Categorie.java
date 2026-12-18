package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "categorie", catalog = "catalogue")
public class Categorie extends EntiteAuditable {

    @Column(length = 50, nullable = false, unique = true)
    private String nom;
}
