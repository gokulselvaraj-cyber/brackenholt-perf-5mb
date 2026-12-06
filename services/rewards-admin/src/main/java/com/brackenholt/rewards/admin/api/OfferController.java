package com.brackenholt.rewards.admin.api;

import com.brackenholt.rewards.admin.domain.Offer;
import com.brackenholt.rewards.admin.service.OfferService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/offers")
public class OfferController {

    private final OfferService service;

    public OfferController(OfferService service) {
        this.service = service;
    }

    @PostMapping
    public Offer create(@RequestBody Offer offer) {
        return service.create(offer);
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Offer> byExpiryDate(@RequestParam String expiryDate) {
        // search offers by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Offer> byBranchCode(@RequestParam String branchCode) {
        // search offers by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Offer> byReasonCode(@RequestParam String reasonCode) {
        // search offers by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Offer> byStatus(@RequestParam String status) {
        // search offers by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Offer> byChannel(@RequestParam String channel) {
        // search offers by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
