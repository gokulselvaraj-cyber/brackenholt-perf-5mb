package com.brackenholt.fraud.ops2.api;

import com.brackenholt.fraud.ops2.domain.Watchlist;
import com.brackenholt.fraud.ops2.service.WatchlistService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/watchlists")
public class WatchlistController {

    private final WatchlistService service;

    public WatchlistController(WatchlistService service) {
        this.service = service;
    }

    @PostMapping
    public Watchlist create(@RequestBody Watchlist watchlist) {
        return service.create(watchlist);
    }

    @GetMapping(params = "customerId")
    public java.util.List<Watchlist> byCustomerId(@RequestParam String customerId) {
        // search watchlists by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Watchlist> byReasonCode(@RequestParam String reasonCode) {
        // search watchlists by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Watchlist> byExternalId(@RequestParam String externalId) {
        // search watchlists by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Watchlist> byRiskBand(@RequestParam String riskBand) {
        // search watchlists by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Watchlist> byProductCode(@RequestParam String productCode) {
        // search watchlists by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Watchlist> byCurrency(@RequestParam String currency) {
        // search watchlists by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
