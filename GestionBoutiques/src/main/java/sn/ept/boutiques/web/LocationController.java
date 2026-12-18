package sn.ept.boutiques.web;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.ept.boutiques.domaine.Location;
import sn.ept.boutiques.service.LocationService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService service;

    public record DemandeLocation(@NotNull Long exemplaireId, @NotNull Long clientId, @NotNull Long employeId) {
    }

    public record DemandeRetour(@NotNull Long boutiqueId) {
    }

    public record LocationDto(Long id, LocalDateTime dateLocation, LocalDateTime dateRetourPrevue,
                              LocalDateTime dateRetour, BigDecimal montant, BigDecimal penalite) {
        static LocationDto de(Location l) {
            return new LocationDto(l.getId(), l.getDateLocation(), l.getDateRetourPrevue(),
                    l.getDateRetour(), l.getMontant(), l.getPenalite());
        }
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LocationDto louer(@Valid @RequestBody DemandeLocation d) {
        return LocationDto.de(service.louer(d.exemplaireId(), d.clientId(), d.employeId()));
    }

    @PostMapping("/{id}/retour")
    public LocationDto rendre(@PathVariable Long id, @Valid @RequestBody DemandeRetour d) {
        return LocationDto.de(service.rendre(id, d.boutiqueId(), LocalDateTime.now()));
    }
}
