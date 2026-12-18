package sn.ept.boutiques.domaine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "utilisateur", catalog = "reseau")
public class Utilisateur extends EntiteAuditable {

    @Column(length = 60, nullable = false, unique = true)
    private String login;

    /** Empreinte BCrypt, jamais le mot de passe en clair. */
    @Column(length = 100, nullable = false)
    private String motDePasseHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column(nullable = false)
    private boolean actif = true;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false, unique = true)
    private Employe employe;
}
