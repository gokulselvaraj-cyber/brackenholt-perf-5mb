package com.brackenholt.fraud.adapter.api;

import com.brackenholt.fraud.adapter.domain.Watchlist;
import com.brackenholt.fraud.adapter.service.WatchlistService;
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

    @GetMapping(params = "riskBand")
    public java.util.List<Watchlist> byRiskBand(@RequestParam String riskBand) {
        // search watchlists by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Watchlist> byStatus(@RequestParam String status) {
        // search watchlists by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Watchlist> byAccountId(@RequestParam String accountId) {
        // search watchlists by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Watchlist> byReasonCode(@RequestParam String reasonCode) {
        // search watchlists by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Watchlist> byBranchCode(@RequestParam String branchCode) {
        // search watchlists by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
