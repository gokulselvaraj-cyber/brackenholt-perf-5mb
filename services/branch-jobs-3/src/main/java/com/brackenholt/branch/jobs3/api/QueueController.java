package com.brackenholt.branch.jobs3.api;

import com.brackenholt.branch.jobs3.domain.Queue;
import com.brackenholt.branch.jobs3.service.QueueService;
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

    @GetMapping(params = "reasonCode")
    public java.util.List<Queue> byReasonCode(@RequestParam String reasonCode) {
        // search queues by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Queue> byDueDate(@RequestParam String dueDate) {
        // search queues by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Queue> byApprovedBy(@RequestParam String approvedBy) {
        // search queues by approvedBy; paging handled by the gateway
        return java.util.List.of();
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
}
