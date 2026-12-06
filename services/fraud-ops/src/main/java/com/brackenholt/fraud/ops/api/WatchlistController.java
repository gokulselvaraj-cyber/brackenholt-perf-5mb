package com.brackenholt.fraud.ops.api;

import com.brackenholt.fraud.ops.domain.Watchlist;
import com.brackenholt.fraud.ops.service.WatchlistService;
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

    @GetMapping(params = "note")
    public java.util.List<Watchlist> byNote(@RequestParam String note) {
        // search watchlists by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Watchlist> byEffectiveDate(@RequestParam String effectiveDate) {
        // search watchlists by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Watchlist> byExternalId(@RequestParam String externalId) {
        // search watchlists by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
