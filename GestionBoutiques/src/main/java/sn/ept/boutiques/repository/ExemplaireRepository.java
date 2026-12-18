package sn.ept.boutiques.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.ept.boutiques.domaine.Exemplaire;

import java.util.List;

public interface ExemplaireRepository extends JpaRepository<Exemplaire, Long> {

    @Query("""
            select e.film.id as filmId, e.film.titre as titre, count(e) as disponibles
            from Exemplaire e
            where e.boutique.id = :boutiqueId and e.statut = DISPONIBLE
            group by e.film.id, e.film.titre
            order by e.film.titre
            """)
    List<LigneStock> stockDisponible(Long boutiqueId);

    interface LigneStock {
        Long getFilmId();

        String getTitre();

        long getDisponibles();
    }
}
