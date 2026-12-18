package fr.epita.proxibanque.web;

import fr.epita.proxibanque.dto.SimulationCreditRequest;
import fr.epita.proxibanque.dto.SimulationCreditResultat;
import fr.epita.proxibanque.service.SimulationCreditService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/simulations/credit")
public class SimulationCreditController {

    private final SimulationCreditService simulationCreditService;

    public SimulationCreditController(SimulationCreditService simulationCreditService) {
        this.simulationCreditService = simulationCreditService;
    }

    @PostMapping
    public SimulationCreditResultat simuler(@Valid @RequestBody SimulationCreditRequest demande) {
        return simulationCreditService.simuler(demande);
    }
}
