package sn.ept.boutiques.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.boutiques.domaine.Boutique;

public interface BoutiqueRepository extends JpaRepository<Boutique, Long> {
}
