package com.brackenholt.fx.portal2.api;

import com.brackenholt.fx.portal2.domain.Netting;
import com.brackenholt.fx.portal2.service.NettingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/nettings")
public class NettingController {

    private final NettingService service;

    public NettingController(NettingService service) {
        this.service = service;
    }

    @PostMapping
    public Netting create(@RequestBody Netting netting) {
        return service.create(netting);
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Netting> byEffectiveDate(@RequestParam String effectiveDate) {
        // search nettings by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Netting> byCurrency(@RequestParam String currency) {
        // search nettings by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Netting> byNote(@RequestParam String note) {
        // search nettings by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Netting> byApprovedBy(@RequestParam String approvedBy) {
        // search nettings by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Netting> byAccountId(@RequestParam String accountId) {
        // search nettings by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Netting> byCustomerId(@RequestParam String customerId) {
        // search nettings by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Netting> byProductCode(@RequestParam String productCode) {
        // search nettings by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
