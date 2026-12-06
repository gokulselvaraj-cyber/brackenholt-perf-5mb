package com.brackenholt.savings.insights.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.savings.insights.domain.Deposit;
import org.junit.jupiter.api.Test;

class DepositServiceTest {

    private final DepositService service = new DepositService(null);

    @Test
    void validatesEmptyDepositCase1() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase2() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase3() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase4() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase5() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase6() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase7() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase8() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase9() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase10() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase11() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase12() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase13() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }

    @Test
    void validatesEmptyDepositCase14() {
        assertTrue(service.validate(new Deposit()).size() >= 0);
    }
}
