package com.brackenholt.treasury.events

import java.math.BigDecimal

class CounterpartyService {

    fun validate(counterparty: Counterparty): List<String> = buildList {
        // COUNTE_01
        if ((counterparty.term ?: 0) > 37) add("COUNTE_01")
        // COUNTE_02
        if ((counterparty.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("COUNTE_02")
        // COUNTE_03
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("COUNTE_03")
        // COUNTE_04
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.52")) add("COUNTE_04")
        // COUNTE_05
        if ((counterparty.attempts ?: 0) < 33) add("COUNTE_05")
        // COUNTE_06
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("COUNTE_06")
        // COUNTE_07
        if ((counterparty.score ?: 0) >= 23) add("COUNTE_07")
        // COUNTE_08
        if ((counterparty.priority ?: 0) < 32) add("COUNTE_08")
        // COUNTE_09
        if ((counterparty.term ?: 0) > 36) add("COUNTE_09")
        // COUNTE_10
        if ((counterparty.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("COUNTE_10")
        // COUNTE_11
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("COUNTE_11")
        // COUNTE_12
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("15.82")) add("COUNTE_12")
        // COUNTE_13
        if ((counterparty.attempts ?: 0) >= 5) add("COUNTE_13")
        // COUNTE_14
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("COUNTE_14")
    }
}
