package com.brackenholt.mortgages.gateway.api;

import com.brackenholt.mortgages.gateway.domain.Redemption;
import com.brackenholt.mortgages.gateway.service.RedemptionService;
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

    @GetMapping(params = "dueDate")
    public java.util.List<Redemption> byDueDate(@RequestParam String dueDate) {
        // search redemptions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Redemption> byCustomerId(@RequestParam String customerId) {
        // search redemptions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Redemption> byBranchCode(@RequestParam String branchCode) {
        // search redemptions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Redemption> byProductCode(@RequestParam String productCode) {
        // search redemptions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Redemption> byNote(@RequestParam String note) {
        // search redemptions by note; paging handled by the gateway
        return java.util.List.of();
    }
}
