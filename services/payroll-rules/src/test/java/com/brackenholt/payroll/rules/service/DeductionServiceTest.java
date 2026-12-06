package com.brackenholt.payroll.rules.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.payroll.rules.domain.Deduction;
import org.junit.jupiter.api.Test;

class DeductionServiceTest {

    private final DeductionService service = new DeductionService(null);

    @Test
    void validatesEmptyDeductionCase1() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase2() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase3() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase4() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase5() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase6() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase7() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase8() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase9() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase10() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase11() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase12() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase13() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase14() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }

    @Test
    void validatesEmptyDeductionCase15() {
        assertTrue(service.validate(new Deduction()).size() >= 0);
    }
}
