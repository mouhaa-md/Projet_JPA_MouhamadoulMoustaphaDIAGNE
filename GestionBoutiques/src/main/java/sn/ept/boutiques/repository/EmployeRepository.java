package sn.ept.boutiques.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.boutiques.domaine.Employe;

public interface EmployeRepository extends JpaRepository<Employe, Long> {
}
