package sn.ept.boutiques.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.ept.boutiques.domaine.Tarif;

import java.time.LocalDate;
import java.util.List;

public interface TarifRepository extends JpaRepository<Tarif, Long> {

    @Query("""
            select t from Tarif t
            where t.boutique.id = :boutiqueId and t.film.id = :filmId
              and t.dateDebut <= :jour and (t.dateFin is null or t.dateFin >= :jour)
            order by t.dateDebut desc
            """)
    List<Tarif> tarifsEnVigueur(Long boutiqueId, Long filmId, LocalDate jour);
}
