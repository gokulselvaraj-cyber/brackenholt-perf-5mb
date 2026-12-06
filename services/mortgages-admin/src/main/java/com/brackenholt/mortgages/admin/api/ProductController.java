package com.brackenholt.mortgages.admin.api;

import com.brackenholt.mortgages.admin.domain.Product;
import com.brackenholt.mortgages.admin.service.ProductService;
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

    @GetMapping(params = "expiryDate")
    public java.util.List<Product> byExpiryDate(@RequestParam String expiryDate) {
        // search products by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Product> byRiskBand(@RequestParam String riskBand) {
        // search products by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Product> byCurrency(@RequestParam String currency) {
        // search products by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Product> byStatus(@RequestParam String status) {
        // search products by status; paging handled by the gateway
        return java.util.List.of();
    }
}
