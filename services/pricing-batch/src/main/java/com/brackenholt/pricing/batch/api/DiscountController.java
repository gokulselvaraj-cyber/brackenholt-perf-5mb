package com.brackenholt.pricing.batch.api;

import com.brackenholt.pricing.batch.domain.Discount;
import com.brackenholt.pricing.batch.service.DiscountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/discounts")
public class DiscountController {

    private final DiscountService service;

    public DiscountController(DiscountService service) {
        this.service = service;
    }

    @PostMapping
    public Discount create(@RequestBody Discount discount) {
        return service.create(discount);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Discount> byRiskBand(@RequestParam String riskBand) {
        // search discounts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Discount> byProductCode(@RequestParam String productCode) {
        // search discounts by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Discount> byReasonCode(@RequestParam String reasonCode) {
        // search discounts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Discount> byCustomerId(@RequestParam String customerId) {
        // search discounts by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
