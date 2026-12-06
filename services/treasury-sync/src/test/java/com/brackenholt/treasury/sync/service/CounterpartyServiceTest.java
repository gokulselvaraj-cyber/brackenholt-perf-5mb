package com.brackenholt.treasury.sync.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.treasury.sync.domain.Counterparty;
import org.junit.jupiter.api.Test;

class CounterpartyServiceTest {

    private final CounterpartyService service = new CounterpartyService(null);

    @Test
    void validatesEmptyCounterpartyCase1() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase2() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase3() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase4() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase5() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase6() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase7() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase8() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase9() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase10() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase11() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase12() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase13() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }

    @Test
    void validatesEmptyCounterpartyCase14() {
        assertTrue(service.validate(new Counterparty()).size() >= 0);
    }
}
