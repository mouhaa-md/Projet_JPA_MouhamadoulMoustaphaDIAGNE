package sn.ept.boutiques;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import sn.ept.boutiques.domaine.*;
import sn.ept.boutiques.repository.ExemplaireRepository;
import sn.ept.boutiques.service.LocationService;
import sn.ept.boutiques.service.RegleMetierException;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class LocationServiceTest {

    @Autowired EntityManager em;
    @Autowired LocationService service;
    @Autowired ExemplaireRepository exemplaires;

    Boutique thies;
    Boutique dakar;
    Exemplaire dvd;
    Client client;
    Employe employe;

    @BeforeEach
    void donnees() {
        Pays senegal = new Pays();
        senegal.setCode("SN");
        senegal.setNom("Senegal");
        senegal.setDevise("XOF");
        em.persist(senegal);
        thies = boutique("THS", "Thies", senegal);
        dakar = boutique("DKR", "Dakar", senegal);

        Langue wolof = new Langue();
        wolof.setCode("wo");
        wolof.setNom("Wolof");
        em.persist(wolof);
        Film film = new Film();
        film.setTitre("Touki Bouki");
        film.setLangue(wolof);
        em.persist(film);

        Tarif tarif = new Tarif();
        tarif.setBoutique(thies);
        tarif.setFilm(film);
        tarif.setPrixLocationJour(new BigDecimal("500"));
        tarif.setPrixVente(new BigDecimal("6000"));
        tarif.setPenaliteJour(new BigDecimal("200"));
        tarif.setDureeLocationJours(3);
        tarif.setDateDebut(LocalDate.now());
        em.persist(tarif);

        dvd = new Exemplaire();
        dvd.setCodeBarre("DVD-0001");
        dvd.setFilm(film);
        dvd.setBoutique(thies);
        dvd.setUsage(UsageExemplaire.LOCATION);
        dvd.setStatut(StatutExemplaire.DISPONIBLE);
        em.persist(dvd);

        client = new Client();
        client.setNumeroCarte("C-1");
        client.setPrenom("Awa");
        client.setNom("Ndiaye");
        em.persist(client);
        employe = new Employe();
        employe.setMatricule("E-1");
        employe.setPrenom("Modou");
        employe.setNom("Fall");
        employe.setEmail("modou@example.org");
        em.persist(employe);
        em.flush();
    }

    private Boutique boutique(String code, String nomVille, Pays pays) {
        Ville ville = new Ville();
        ville.setNom(nomVille);
        ville.setPays(pays);
        em.persist(ville);
        Adresse adresse = new Adresse();
        adresse.setLigne1("Centre ville");
        adresse.setVille(ville);
        em.persist(adresse);
        Boutique b = new Boutique();
        b.setCode(code);
        b.setNom("Boutique " + nomVille);
        b.setAdresse(adresse);
        em.persist(b);
        return b;
    }

    @Test
    void uneLocationRendLExemplaireIndisponible() {
        Location location = service.louer(dvd.getId(), client.getId(), employe.getId());

        assertEquals(0, new BigDecimal("1500").compareTo(location.getMontant()));
        assertEquals(StatutExemplaire.LOUE, dvd.getStatut());
        assertTrue(exemplaires.stockDisponible(thies.getId()).isEmpty());
        assertThrows(RegleMetierException.class,
                () -> service.louer(dvd.getId(), client.getId(), employe.getId()));
    }

    @Test
    void unRetourEnRetardDansUneAutreBoutiqueDeplaceLeStock() {
        Location location = service.louer(dvd.getId(), client.getId(), employe.getId());
        service.rendre(location.getId(), dakar.getId(), location.getDateRetourPrevue().plusDays(2));

        assertEquals(0, new BigDecimal("400").compareTo(location.getPenalite()));
        assertEquals(1, exemplaires.stockDisponible(dakar.getId()).size());
        assertTrue(exemplaires.stockDisponible(thies.getId()).isEmpty());
    }
}
