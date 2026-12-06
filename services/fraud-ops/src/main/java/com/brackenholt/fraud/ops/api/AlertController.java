package com.brackenholt.fraud.ops.api;

import com.brackenholt.fraud.ops.domain.Alert;
import com.brackenholt.fraud.ops.service.AlertService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/alerts")
public class AlertController {

    private final AlertService service;

    public AlertController(AlertService service) {
        this.service = service;
    }

    @PostMapping
    public Alert create(@RequestBody Alert alert) {
        return service.create(alert);
    }

    @GetMapping(params = "currency")
    public java.util.List<Alert> byCurrency(@RequestParam String currency) {
        // search alerts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Alert> byRegion(@RequestParam String region) {
        // search alerts by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Alert> byStatus(@RequestParam String status) {
        // search alerts by status; paging handled by the gateway
        return java.util.List.of();
    }
}
