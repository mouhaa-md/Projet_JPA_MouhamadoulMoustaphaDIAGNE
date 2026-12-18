package sn.ept.boutiques.web;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.ept.boutiques.repository.BoutiqueRepository;
import sn.ept.boutiques.repository.ExemplaireRepository;

import java.util.List;

@RestController
@RequestMapping("/api/boutiques")
@RequiredArgsConstructor
public class BoutiqueController {

    private final BoutiqueRepository boutiques;
    private final ExemplaireRepository exemplaires;

    public record BoutiqueDto(Long id, String code, String nom, boolean active) {
    }

    @GetMapping
    public List<BoutiqueDto> lister() {
        return boutiques.findAll().stream()
                .map(b -> new BoutiqueDto(b.getId(), b.getCode(), b.getNom(), b.isActive()))
                .toList();
    }

    @GetMapping("/{id}/stock")
    public List<ExemplaireRepository.LigneStock> stock(@PathVariable Long id) {
        return exemplaires.stockDisponible(id);
    }
}
