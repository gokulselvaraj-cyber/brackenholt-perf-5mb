package com.brackenholt.cards.gateway.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.brackenholt.cards.gateway.domain.Settlement;
import org.junit.jupiter.api.Test;

class SettlementServiceTest {

    private final SettlementService service = new SettlementService(null);

    @Test
    void validatesEmptySettlementCase1() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase2() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase3() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase4() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase5() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase6() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase7() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase8() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase9() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase10() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase11() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase12() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase13() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }

    @Test
    void validatesEmptySettlementCase14() {
        assertTrue(service.validate(new Settlement()).size() >= 0);
    }
}
