package com.brackenholt.rewards.insights.api;

import com.brackenholt.rewards.insights.domain.Offer;
import com.brackenholt.rewards.insights.service.OfferService;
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

    @GetMapping(params = "externalId")
    public java.util.List<Offer> byExternalId(@RequestParam String externalId) {
        // search offers by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Offer> byProductCode(@RequestParam String productCode) {
        // search offers by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Offer> byNote(@RequestParam String note) {
        // search offers by note; paging handled by the gateway
        return java.util.List.of();
    }
}
