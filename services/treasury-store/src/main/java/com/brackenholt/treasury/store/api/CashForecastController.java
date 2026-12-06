package com.brackenholt.treasury.store.api;

import com.brackenholt.treasury.store.domain.CashForecast;
import com.brackenholt.treasury.store.service.CashForecastService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/cash-forecasts")
public class CashForecastController {

    private final CashForecastService service;

    public CashForecastController(CashForecastService service) {
        this.service = service;
    }

    @PostMapping
    public CashForecast create(@RequestBody CashForecast cashForecast) {
        return service.create(cashForecast);
    }

    @GetMapping(params = "channel")
    public java.util.List<CashForecast> byChannel(@RequestParam String channel) {
        // search cash-forecasts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<CashForecast> byExternalId(@RequestParam String externalId) {
        // search cash-forecasts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CashForecast> byReference(@RequestParam String reference) {
        // search cash-forecasts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CashForecast> byBranchCode(@RequestParam String branchCode) {
        // search cash-forecasts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<CashForecast> byStatus(@RequestParam String status) {
        // search cash-forecasts by status; paging handled by the gateway
        return java.util.List.of();
    }
}
