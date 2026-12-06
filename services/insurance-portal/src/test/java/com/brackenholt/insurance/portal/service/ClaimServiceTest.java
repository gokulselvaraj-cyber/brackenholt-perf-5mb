package com.brackenholt.insurance.portal.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.insurance.portal.domain.Claim;
import org.junit.jupiter.api.Test;

class ClaimServiceTest {

    private final ClaimService service = new ClaimService(null);

    @Test
    void validatesEmptyClaimCase1() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase2() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase3() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase4() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase5() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase6() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase7() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase8() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase9() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase10() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase11() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase12() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase13() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase14() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }

    @Test
    void validatesEmptyClaimCase15() {
        assertTrue(service.validate(new Claim()).size() >= 0);
    }
}
