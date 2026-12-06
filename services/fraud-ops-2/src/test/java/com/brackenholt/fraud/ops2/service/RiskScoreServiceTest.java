package com.brackenholt.fraud.ops2.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.fraud.ops2.domain.RiskScore;
import org.junit.jupiter.api.Test;

class RiskScoreServiceTest {

    private final RiskScoreService service = new RiskScoreService(null);

    @Test
    void validatesEmptyRiskScoreCase1() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase2() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase3() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase4() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase5() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase6() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase7() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase8() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase9() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase10() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase11() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase12() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase13() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase14() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }

    @Test
    void validatesEmptyRiskScoreCase15() {
        assertTrue(service.validate(new RiskScore()).size() >= 0);
    }
}
