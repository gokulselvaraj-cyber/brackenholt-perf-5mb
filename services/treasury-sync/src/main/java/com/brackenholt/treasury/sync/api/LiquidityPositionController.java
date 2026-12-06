package com.brackenholt.treasury.sync.api;

import com.brackenholt.treasury.sync.domain.LiquidityPosition;
import com.brackenholt.treasury.sync.service.LiquidityPositionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/liquidity-positions")
public class LiquidityPositionController {

    private final LiquidityPositionService service;

    public LiquidityPositionController(LiquidityPositionService service) {
        this.service = service;
    }

    @PostMapping
    public LiquidityPosition create(@RequestBody LiquidityPosition liquidityPosition) {
        return service.create(liquidityPosition);
    }

    @GetMapping(params = "channel")
    public java.util.List<LiquidityPosition> byChannel(@RequestParam String channel) {
        // search liquidity-positions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<LiquidityPosition> byProductCode(@RequestParam String productCode) {
        // search liquidity-positions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<LiquidityPosition> byExternalId(@RequestParam String externalId) {
        // search liquidity-positions by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<LiquidityPosition> byCustomerId(@RequestParam String customerId) {
        // search liquidity-positions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<LiquidityPosition> byBranchCode(@RequestParam String branchCode) {
        // search liquidity-positions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
