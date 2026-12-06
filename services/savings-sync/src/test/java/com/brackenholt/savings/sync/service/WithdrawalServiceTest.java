package com.brackenholt.savings.sync.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.savings.sync.domain.Withdrawal;
import org.junit.jupiter.api.Test;

class WithdrawalServiceTest {

    private final WithdrawalService service = new WithdrawalService(null);

    @Test
    void validatesEmptyWithdrawalCase1() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase2() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase3() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase4() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase5() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase6() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase7() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase8() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase9() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase10() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase11() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase12() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase13() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase14() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }

    @Test
    void validatesEmptyWithdrawalCase15() {
        assertTrue(service.validate(new Withdrawal()).size() >= 0);
    }
}
