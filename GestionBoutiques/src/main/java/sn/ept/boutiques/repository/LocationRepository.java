package sn.ept.boutiques.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.boutiques.domaine.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {
}
