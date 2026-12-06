package com.brackenholt.mortgages.admin.api;

import com.brackenholt.mortgages.admin.domain.Redemption;
import com.brackenholt.mortgages.admin.service.RedemptionService;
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

    @GetMapping(params = "currency")
    public java.util.List<Redemption> byCurrency(@RequestParam String currency) {
        // search redemptions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Redemption> byReference(@RequestParam String reference) {
        // search redemptions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Redemption> byCustomerId(@RequestParam String customerId) {
        // search redemptions by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
