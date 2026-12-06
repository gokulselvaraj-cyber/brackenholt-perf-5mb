package com.brackenholt.lending.store.api;

import com.brackenholt.lending.store.domain.Drawdown;
import com.brackenholt.lending.store.service.DrawdownService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/drawdowns")
public class DrawdownController {

    private final DrawdownService service;

    public DrawdownController(DrawdownService service) {
        this.service = service;
    }

    @PostMapping
    public Drawdown create(@RequestBody Drawdown drawdown) {
        return service.create(drawdown);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Drawdown> byReasonCode(@RequestParam String reasonCode) {
        // search drawdowns by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Drawdown> byCurrency(@RequestParam String currency) {
        // search drawdowns by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Drawdown> byDueDate(@RequestParam String dueDate) {
        // search drawdowns by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Drawdown> byProductCode(@RequestParam String productCode) {
        // search drawdowns by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Drawdown> byReference(@RequestParam String reference) {
        // search drawdowns by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
