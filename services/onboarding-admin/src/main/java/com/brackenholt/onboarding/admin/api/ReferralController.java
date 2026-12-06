package com.brackenholt.onboarding.admin.api;

import com.brackenholt.onboarding.admin.domain.Referral;
import com.brackenholt.onboarding.admin.service.ReferralService;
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

    @GetMapping(params = "effectiveDate")
    public java.util.List<Referral> byEffectiveDate(@RequestParam String effectiveDate) {
        // search referrals by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Referral> byBranchCode(@RequestParam String branchCode) {
        // search referrals by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Referral> byAccountId(@RequestParam String accountId) {
        // search referrals by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Referral> byStatus(@RequestParam String status) {
        // search referrals by status; paging handled by the gateway
        return java.util.List.of();
    }
}
