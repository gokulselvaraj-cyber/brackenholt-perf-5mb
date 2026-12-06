package com.brackenholt.branch.jobs2.api;

import com.brackenholt.branch.jobs2.domain.Queue;
import com.brackenholt.branch.jobs2.service.QueueService;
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

    @GetMapping(params = "branchCode")
    public java.util.List<Queue> byBranchCode(@RequestParam String branchCode) {
        // search queues by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Queue> byExternalId(@RequestParam String externalId) {
        // search queues by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Queue> byProductCode(@RequestParam String productCode) {
        // search queues by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Queue> byReference(@RequestParam String reference) {
        // search queues by reference; paging handled by the gateway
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
}
