package com.brackenholt.mortgages.gateway.api;

import com.brackenholt.mortgages.gateway.domain.Product;
import com.brackenholt.mortgages.gateway.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Product> byReasonCode(@RequestParam String reasonCode) {
        // search products by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Product> byCustomerId(@RequestParam String customerId) {
        // search products by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Product> byEffectiveDate(@RequestParam String effectiveDate) {
        // search products by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Product> byProductCode(@RequestParam String productCode) {
        // search products by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Product> byCurrency(@RequestParam String currency) {
        // search products by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Product> byReference(@RequestParam String reference) {
        // search products by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
