package sn.ept.boutiques.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.ept.boutiques.domaine.*;
import sn.ept.boutiques.repository.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
@Transactional
public class LocationService {

    private final LocationRepository locations;
    private final ExemplaireRepository exemplaires;
    private final TarifRepository tarifs;
    private final ClientRepository clients;
    private final EmployeRepository employes;
    private final BoutiqueRepository boutiques;

    public Location louer(Long exemplaireId, Long clientId, Long employeId) {
        Exemplaire exemplaire = exemplaires.findById(exemplaireId)
                .orElseThrow(() -> new EntityNotFoundException("Exemplaire introuvable"));
        Client client = clients.findById(clientId)
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable"));
        Employe employe = employes.findById(employeId)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable"));

        if (exemplaire.getUsage() != UsageExemplaire.LOCATION) {
            throw new RegleMetierException("Cet exemplaire est reserve a la vente");
        }
        if (exemplaire.getStatut() != StatutExemplaire.DISPONIBLE) {
            throw new RegleMetierException("Exemplaire non disponible");
        }
        if (!client.isActif()) {
            throw new RegleMetierException("Client inactif");
        }

        Boutique boutique = exemplaire.getBoutique();
        Tarif tarif = tarifs.tarifsEnVigueur(boutique.getId(), exemplaire.getFilm().getId(), LocalDate.now())
                .stream().findFirst()
                .orElseThrow(() -> new RegleMetierException("Aucun tarif pour ce film dans cette boutique"));

        LocalDateTime maintenant = LocalDateTime.now();
        Location location = new Location();
        location.setExemplaire(exemplaire);
        location.setClient(client);
        location.setEmploye(employe);
        location.setBoutique(boutique);
        location.setDateLocation(maintenant);
        location.setDateRetourPrevue(maintenant.plusDays(tarif.getDureeLocationJours()));
        location.setMontant(tarif.getPrixLocationJour().multiply(BigDecimal.valueOf(tarif.getDureeLocationJours())));
        location.setPenaliteJour(tarif.getPenaliteJour());

        exemplaire.setStatut(StatutExemplaire.LOUE);
        return locations.save(location);
    }

    /** Le DVD peut etre rendu dans une autre boutique : il rejoint alors le stock de celle-ci. */
    public Location rendre(Long locationId, Long boutiqueRetourId, LocalDateTime dateRetour) {
        Location location = locations.findById(locationId)
                .orElseThrow(() -> new EntityNotFoundException("Location introuvable"));
        Boutique retour = boutiques.findById(boutiqueRetourId)
                .orElseThrow(() -> new EntityNotFoundException("Boutique introuvable"));
        if (location.getDateRetour() != null) {
            throw new RegleMetierException("Location deja cloturee");
        }

        location.setDateRetour(dateRetour);
        location.setBoutiqueRetour(retour);
        long joursRetard = ChronoUnit.DAYS.between(
                location.getDateRetourPrevue().toLocalDate(), dateRetour.toLocalDate());
        if (joursRetard > 0) {
            location.setPenalite(location.getPenaliteJour().multiply(BigDecimal.valueOf(joursRetard)));
        }

        Exemplaire exemplaire = location.getExemplaire();
        exemplaire.setBoutique(retour);
        exemplaire.setStatut(StatutExemplaire.DISPONIBLE);
        return location;
    }
}
