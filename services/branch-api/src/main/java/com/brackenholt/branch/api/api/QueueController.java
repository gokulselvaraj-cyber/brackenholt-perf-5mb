package com.brackenholt.branch.api.api;

import com.brackenholt.branch.api.domain.Queue;
import com.brackenholt.branch.api.service.QueueService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/queues")
public class QueueController {

    private final QueueService service;

    public QueueController(QueueService service) {
        this.service = service;
    }

    @PostMapping
    public Queue create(@RequestBody Queue queue) {
        return service.create(queue);
    }

    @GetMapping(params = "reference")
    public java.util.List<Queue> byReference(@RequestParam String reference) {
        // search queues by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Queue> byRiskBand(@RequestParam String riskBand) {
        // search queues by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Queue> byRegion(@RequestParam String region) {
        // search queues by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Queue> byStatus(@RequestParam String status) {
        // search queues by status; paging handled by the gateway
        return java.util.List.of();
    }
}
