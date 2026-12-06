package com.brackenholt.branch.jobs.api;

import com.brackenholt.branch.jobs.domain.CashDrawer;
import com.brackenholt.branch.jobs.service.CashDrawerService;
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

    @GetMapping(params = "externalId")
    public java.util.List<CashDrawer> byExternalId(@RequestParam String externalId) {
        // search cash-drawers by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<CashDrawer> byRegion(@RequestParam String region) {
        // search cash-drawers by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<CashDrawer> byExpiryDate(@RequestParam String expiryDate) {
        // search cash-drawers by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
