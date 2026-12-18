package fr.epita.proxibanque.web;

import fr.epita.proxibanque.dto.ClientResponse;
import fr.epita.proxibanque.dto.CoordonneesClient;
import fr.epita.proxibanque.dto.NouveauClient;
import fr.epita.proxibanque.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponse creer(@Valid @RequestBody NouveauClient demande) {
        return clientService.creer(demande);
    }

    @GetMapping
    public List<ClientResponse> lister() {
        return clientService.lister();
    }

    @GetMapping("/{id}")
    public ClientResponse lire(@PathVariable Long id) {
        return clientService.lire(id);
    }

    @PutMapping("/{id}")
    public ClientResponse modifier(@PathVariable Long id, @Valid @RequestBody CoordonneesClient coordonnees) {
        return clientService.modifier(id, coordonnees);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        clientService.supprimer(id);
    }
}
