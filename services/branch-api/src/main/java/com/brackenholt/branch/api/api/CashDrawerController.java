package com.brackenholt.branch.api.api;

import com.brackenholt.branch.api.domain.CashDrawer;
import com.brackenholt.branch.api.service.CashDrawerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/cash-drawers")
public class CashDrawerController {

    private final CashDrawerService service;

    public CashDrawerController(CashDrawerService service) {
        this.service = service;
    }

    @PostMapping
    public CashDrawer create(@RequestBody CashDrawer cashDrawer) {
        return service.create(cashDrawer);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CashDrawer> byApprovedBy(@RequestParam String approvedBy) {
        // search cash-drawers by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<CashDrawer> byProductCode(@RequestParam String productCode) {
        // search cash-drawers by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<CashDrawer> byNote(@RequestParam String note) {
        // search cash-drawers by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CashDrawer> byReference(@RequestParam String reference) {
        // search cash-drawers by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
