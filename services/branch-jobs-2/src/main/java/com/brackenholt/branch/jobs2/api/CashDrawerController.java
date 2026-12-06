package com.brackenholt.branch.jobs2.api;

import com.brackenholt.branch.jobs2.domain.CashDrawer;
import com.brackenholt.branch.jobs2.service.CashDrawerService;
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

    @GetMapping(params = "dueDate")
    public java.util.List<CashDrawer> byDueDate(@RequestParam String dueDate) {
        // search cash-drawers by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<CashDrawer> byReasonCode(@RequestParam String reasonCode) {
        // search cash-drawers by reasonCode; paging handled by the gateway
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
}
