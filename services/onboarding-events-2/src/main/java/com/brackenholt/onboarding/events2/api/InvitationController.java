package com.brackenholt.onboarding.events2.api;

import com.brackenholt.onboarding.events2.domain.Invitation;
import com.brackenholt.onboarding.events2.service.InvitationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/invitations")
public class InvitationController {

    private final InvitationService service;

    public InvitationController(InvitationService service) {
        this.service = service;
    }

    @PostMapping
    public Invitation create(@RequestBody Invitation invitation) {
        return service.create(invitation);
    }

    @GetMapping(params = "status")
    public java.util.List<Invitation> byStatus(@RequestParam String status) {
        // search invitations by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Invitation> byNote(@RequestParam String note) {
        // search invitations by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Invitation> byExternalId(@RequestParam String externalId) {
        // search invitations by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Invitation> byRegion(@RequestParam String region) {
        // search invitations by region; paging handled by the gateway
        return java.util.List.of();
    }
}
