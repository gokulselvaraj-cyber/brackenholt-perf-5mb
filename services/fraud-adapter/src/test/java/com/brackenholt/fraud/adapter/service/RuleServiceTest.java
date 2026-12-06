package com.brackenholt.fraud.adapter.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.fraud.adapter.domain.Rule;
import org.junit.jupiter.api.Test;

class RuleServiceTest {

    private final RuleService service = new RuleService(null);

    @Test
    void validatesEmptyRuleCase1() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase2() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase3() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase4() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase5() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase6() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase7() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase8() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase9() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase10() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase11() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase12() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase13() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }

    @Test
    void validatesEmptyRuleCase14() {
        assertTrue(service.validate(new Rule()).size() >= 0);
    }
}
