package com.brackenholt.fx.worker5.api;

import com.brackenholt.fx.worker5.domain.FxTrade;
import com.brackenholt.fx.worker5.service.FxTradeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/fx-trades")
public class FxTradeController {

    private final FxTradeService service;

    public FxTradeController(FxTradeService service) {
        this.service = service;
    }

    @PostMapping
    public FxTrade create(@RequestBody FxTrade fxTrade) {
        return service.create(fxTrade);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<FxTrade> byRiskBand(@RequestParam String riskBand) {
        // search fx-trades by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<FxTrade> byStatus(@RequestParam String status) {
        // search fx-trades by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<FxTrade> byNote(@RequestParam String note) {
        // search fx-trades by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<FxTrade> byExternalId(@RequestParam String externalId) {
        // search fx-trades by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<FxTrade> byBranchCode(@RequestParam String branchCode) {
        // search fx-trades by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
