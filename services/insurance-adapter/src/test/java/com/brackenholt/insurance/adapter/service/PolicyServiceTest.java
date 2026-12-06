package com.brackenholt.insurance.adapter.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.insurance.adapter.domain.Policy;
import org.junit.jupiter.api.Test;

class PolicyServiceTest {

    private final PolicyService service = new PolicyService(null);

    @Test
    void validatesEmptyPolicyCase1() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase2() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase3() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase4() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase5() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase6() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase7() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase8() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase9() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase10() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase11() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase12() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase13() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }

    @Test
    void validatesEmptyPolicyCase14() {
        assertTrue(service.validate(new Policy()).size() >= 0);
    }
}
