package sn.ept.boutiques.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.boutiques.domaine.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
