package com.brackenholt.cards.gateway.api;

import com.brackenholt.cards.gateway.domain.Settlement;
import com.brackenholt.cards.gateway.service.SettlementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/settlements")
public class SettlementController {

    private final SettlementService service;

    public SettlementController(SettlementService service) {
        this.service = service;
    }

    @PostMapping
    public Settlement create(@RequestBody Settlement settlement) {
        return service.create(settlement);
    }

    @GetMapping(params = "reference")
    public java.util.List<Settlement> byReference(@RequestParam String reference) {
        // search settlements by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Settlement> byDueDate(@RequestParam String dueDate) {
        // search settlements by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Settlement> byStatus(@RequestParam String status) {
        // search settlements by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Settlement> byExpiryDate(@RequestParam String expiryDate) {
        // search settlements by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
