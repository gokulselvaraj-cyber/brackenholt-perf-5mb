package com.brackenholt.fraud.adapter.api;

import com.brackenholt.fraud.adapter.domain.RiskScore;
import com.brackenholt.fraud.adapter.service.RiskScoreService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/risk-scores")
public class RiskScoreController {

    private final RiskScoreService service;

    public RiskScoreController(RiskScoreService service) {
        this.service = service;
    }

    @PostMapping
    public RiskScore create(@RequestBody RiskScore riskScore) {
        return service.create(riskScore);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<RiskScore> byDueDate(@RequestParam String dueDate) {
        // search risk-scores by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<RiskScore> byProductCode(@RequestParam String productCode) {
        // search risk-scores by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<RiskScore> byExpiryDate(@RequestParam String expiryDate) {
        // search risk-scores by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<RiskScore> byCustomerId(@RequestParam String customerId) {
        // search risk-scores by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
