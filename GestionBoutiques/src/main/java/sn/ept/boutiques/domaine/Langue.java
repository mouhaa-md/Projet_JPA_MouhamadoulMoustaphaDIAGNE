package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "langue", catalog = "catalogue")
public class Langue extends EntiteAuditable {

    @Column(length = 5, nullable = false, unique = true)
    private String code;

    @Column(length = 50, nullable = false)
    private String nom;
}
