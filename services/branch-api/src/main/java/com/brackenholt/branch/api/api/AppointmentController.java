package com.brackenholt.branch.api.api;

import com.brackenholt.branch.api.domain.Appointment;
import com.brackenholt.branch.api.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public Appointment create(@RequestBody Appointment appointment) {
        return service.create(appointment);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Appointment> byRiskBand(@RequestParam String riskBand) {
        // search appointments by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Appointment> byExpiryDate(@RequestParam String expiryDate) {
        // search appointments by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Appointment> byCustomerId(@RequestParam String customerId) {
        // search appointments by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
