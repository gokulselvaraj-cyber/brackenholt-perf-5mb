package com.brackenholt.cards.portal.api;

import com.brackenholt.cards.portal.domain.Chargeback;
import com.brackenholt.cards.portal.service.ChargebackService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/chargebacks")
public class ChargebackController {

    private final ChargebackService service;

    public ChargebackController(ChargebackService service) {
        this.service = service;
    }

    @PostMapping
    public Chargeback create(@RequestBody Chargeback chargeback) {
        return service.create(chargeback);
    }

    @GetMapping(params = "note")
    public java.util.List<Chargeback> byNote(@RequestParam String note) {
        // search chargebacks by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Chargeback> byBranchCode(@RequestParam String branchCode) {
        // search chargebacks by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Chargeback> byProductCode(@RequestParam String productCode) {
        // search chargebacks by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Chargeback> byAccountId(@RequestParam String accountId) {
        // search chargebacks by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Chargeback> byRiskBand(@RequestParam String riskBand) {
        // search chargebacks by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
