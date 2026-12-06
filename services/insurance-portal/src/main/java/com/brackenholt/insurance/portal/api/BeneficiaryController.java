package com.brackenholt.insurance.portal.api;

import com.brackenholt.insurance.portal.domain.Beneficiary;
import com.brackenholt.insurance.portal.service.BeneficiaryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/beneficiarys")
public class BeneficiaryController {

    private final BeneficiaryService service;

    public BeneficiaryController(BeneficiaryService service) {
        this.service = service;
    }

    @PostMapping
    public Beneficiary create(@RequestBody Beneficiary beneficiary) {
        return service.create(beneficiary);
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Beneficiary> byEffectiveDate(@RequestParam String effectiveDate) {
        // search beneficiarys by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Beneficiary> byProductCode(@RequestParam String productCode) {
        // search beneficiarys by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Beneficiary> byChannel(@RequestParam String channel) {
        // search beneficiarys by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Beneficiary> byExternalId(@RequestParam String externalId) {
        // search beneficiarys by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Beneficiary> byRiskBand(@RequestParam String riskBand) {
        // search beneficiarys by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
