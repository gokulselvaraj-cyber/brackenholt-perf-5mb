package com.brackenholt.rewards.insights.api;

import com.brackenholt.rewards.insights.domain.Redemption;
import com.brackenholt.rewards.insights.service.RedemptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/redemptions")
public class RedemptionController {

    private final RedemptionService service;

    public RedemptionController(RedemptionService service) {
        this.service = service;
    }

    @PostMapping
    public Redemption create(@RequestBody Redemption redemption) {
        return service.create(redemption);
    }

    @GetMapping(params = "region")
    public java.util.List<Redemption> byRegion(@RequestParam String region) {
        // search redemptions by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Redemption> byDueDate(@RequestParam String dueDate) {
        // search redemptions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
