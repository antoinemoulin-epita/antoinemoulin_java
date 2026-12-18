package fr.epita.proxibanque.web;

import fr.epita.proxibanque.dto.VirementEffectue;
import fr.epita.proxibanque.dto.VirementRequest;
import fr.epita.proxibanque.service.VirementService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/virements")
public class VirementController {

    private final VirementService virementService;

    public VirementController(VirementService virementService) {
        this.virementService = virementService;
    }

    @PostMapping
    public VirementEffectue virer(@Valid @RequestBody VirementRequest demande) {
        return virementService.virer(demande.compteSource(), demande.compteDestination(), demande.montant());
    }
}
