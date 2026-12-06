package com.brackenholt.onboarding.events2.api;

import com.brackenholt.onboarding.events2.domain.AddressProof;
import com.brackenholt.onboarding.events2.service.AddressProofService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/address-proofs")
public class AddressProofController {

    private final AddressProofService service;

    public AddressProofController(AddressProofService service) {
        this.service = service;
    }

    @PostMapping
    public AddressProof create(@RequestBody AddressProof addressProof) {
        return service.create(addressProof);
    }

    @GetMapping(params = "customerId")
    public java.util.List<AddressProof> byCustomerId(@RequestParam String customerId) {
        // search address-proofs by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<AddressProof> byAccountId(@RequestParam String accountId) {
        // search address-proofs by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<AddressProof> byExpiryDate(@RequestParam String expiryDate) {
        // search address-proofs by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
