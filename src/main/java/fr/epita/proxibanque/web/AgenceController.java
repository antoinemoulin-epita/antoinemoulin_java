package fr.epita.proxibanque.web;

import fr.epita.proxibanque.dto.AuditResultat;
import fr.epita.proxibanque.service.AuditService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agences")
public class AgenceController {

    private final AuditService auditService;

    public AgenceController(AuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping("/{id}/audit")
    public AuditResultat auditer(@PathVariable String id) {
        return auditService.auditer(id);
    }
}
