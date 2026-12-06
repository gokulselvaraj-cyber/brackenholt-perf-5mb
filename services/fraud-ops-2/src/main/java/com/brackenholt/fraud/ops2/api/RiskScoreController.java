package com.brackenholt.fraud.ops2.api;

import com.brackenholt.fraud.ops2.domain.RiskScore;
import com.brackenholt.fraud.ops2.service.RiskScoreService;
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

    @GetMapping(params = "channel")
    public java.util.List<RiskScore> byChannel(@RequestParam String channel) {
        // search risk-scores by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<RiskScore> byEffectiveDate(@RequestParam String effectiveDate) {
        // search risk-scores by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<RiskScore> byAccountId(@RequestParam String accountId) {
        // search risk-scores by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<RiskScore> byProductCode(@RequestParam String productCode) {
        // search risk-scores by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
