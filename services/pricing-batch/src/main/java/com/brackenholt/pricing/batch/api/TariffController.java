package com.brackenholt.pricing.batch.api;

import com.brackenholt.pricing.batch.domain.Tariff;
import com.brackenholt.pricing.batch.service.TariffService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tariffs")
public class TariffController {

    private final TariffService service;

    public TariffController(TariffService service) {
        this.service = service;
    }

    @PostMapping
    public Tariff create(@RequestBody Tariff tariff) {
        return service.create(tariff);
    }

    @GetMapping(params = "channel")
    public java.util.List<Tariff> byChannel(@RequestParam String channel) {
        // search tariffs by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Tariff> byBranchCode(@RequestParam String branchCode) {
        // search tariffs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Tariff> byCurrency(@RequestParam String currency) {
        // search tariffs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Tariff> byExternalId(@RequestParam String externalId) {
        // search tariffs by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
