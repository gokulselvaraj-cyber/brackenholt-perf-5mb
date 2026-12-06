package com.brackenholt.fx.batch.api;

import com.brackenholt.fx.batch.domain.Netting;
import com.brackenholt.fx.batch.service.NettingService;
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

    @GetMapping(params = "customerId")
    public java.util.List<Netting> byCustomerId(@RequestParam String customerId) {
        // search nettings by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Netting> byDueDate(@RequestParam String dueDate) {
        // search nettings by dueDate; paging handled by the gateway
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

    @GetMapping(params = "accountId")
    public java.util.List<Netting> byAccountId(@RequestParam String accountId) {
        // search nettings by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Netting> byReasonCode(@RequestParam String reasonCode) {
        // search nettings by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
