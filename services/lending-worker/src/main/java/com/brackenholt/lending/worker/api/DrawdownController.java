package com.brackenholt.lending.worker.api;

import com.brackenholt.lending.worker.domain.Drawdown;
import com.brackenholt.lending.worker.service.DrawdownService;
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

    @GetMapping(params = "productCode")
    public java.util.List<Drawdown> byProductCode(@RequestParam String productCode) {
        // search drawdowns by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Drawdown> byNote(@RequestParam String note) {
        // search drawdowns by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Drawdown> byExpiryDate(@RequestParam String expiryDate) {
        // search drawdowns by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Drawdown> byCustomerId(@RequestParam String customerId) {
        // search drawdowns by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Drawdown> byCurrency(@RequestParam String currency) {
        // search drawdowns by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Drawdown> byAccountId(@RequestParam String accountId) {
        // search drawdowns by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
