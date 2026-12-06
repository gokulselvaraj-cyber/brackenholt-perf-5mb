package com.brackenholt.savings.insights.api;

import com.brackenholt.savings.insights.domain.Maturity;
import com.brackenholt.savings.insights.service.MaturityService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/maturitys")
public class MaturityController {

    private final MaturityService service;

    public MaturityController(MaturityService service) {
        this.service = service;
    }

    @PostMapping
    public Maturity create(@RequestBody Maturity maturity) {
        return service.create(maturity);
    }

    @GetMapping(params = "region")
    public java.util.List<Maturity> byRegion(@RequestParam String region) {
        // search maturitys by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Maturity> byNote(@RequestParam String note) {
        // search maturitys by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Maturity> byApprovedBy(@RequestParam String approvedBy) {
        // search maturitys by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Maturity> byBranchCode(@RequestParam String branchCode) {
        // search maturitys by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Maturity> byReasonCode(@RequestParam String reasonCode) {
        // search maturitys by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Maturity> byChannel(@RequestParam String channel) {
        // search maturitys by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Maturity> byCustomerId(@RequestParam String customerId) {
        // search maturitys by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
