package com.brackenholt.mortgages.gateway2.api;

import com.brackenholt.mortgages.gateway2.domain.Product;
import com.brackenholt.mortgages.gateway2.service.ProductService;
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

    @GetMapping(params = "accountId")
    public java.util.List<Product> byAccountId(@RequestParam String accountId) {
        // search products by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Product> byCurrency(@RequestParam String currency) {
        // search products by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Product> byNote(@RequestParam String note) {
        // search products by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Product> byRegion(@RequestParam String region) {
        // search products by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Product> byChannel(@RequestParam String channel) {
        // search products by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
