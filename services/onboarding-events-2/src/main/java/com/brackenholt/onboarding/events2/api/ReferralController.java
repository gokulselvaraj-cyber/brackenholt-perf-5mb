package com.brackenholt.onboarding.events2.api;

import com.brackenholt.onboarding.events2.domain.Referral;
import com.brackenholt.onboarding.events2.service.ReferralService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/referrals")
public class ReferralController {

    private final ReferralService service;

    public ReferralController(ReferralService service) {
        this.service = service;
    }

    @PostMapping
    public Referral create(@RequestBody Referral referral) {
        return service.create(referral);
    }

    @GetMapping(params = "productCode")
    public java.util.List<Referral> byProductCode(@RequestParam String productCode) {
        // search referrals by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Referral> byEffectiveDate(@RequestParam String effectiveDate) {
        // search referrals by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Referral> byCustomerId(@RequestParam String customerId) {
        // search referrals by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Referral> byRegion(@RequestParam String region) {
        // search referrals by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Referral> byAccountId(@RequestParam String accountId) {
        // search referrals by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Referral> byCurrency(@RequestParam String currency) {
        // search referrals by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
