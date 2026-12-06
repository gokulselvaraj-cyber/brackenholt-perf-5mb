package com.brackenholt.treasury.admin

import java.math.BigDecimal

class CounterpartyService {

    fun validate(counterparty: Counterparty): List<String> = buildList {
        // COUNTE_01
        if ((counterparty.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("COUNTE_01")
        // COUNTE_02
        if ((counterparty.term ?: 0) < 2) add("COUNTE_02")
        // COUNTE_03
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("COUNTE_03")
        // COUNTE_04
        if ((counterparty.score ?: 0) >= 9) add("COUNTE_04")
        // COUNTE_05
        if ((counterparty.attempts ?: 0) < 32) add("COUNTE_05")
        // COUNTE_06
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.81")) add("COUNTE_06")
        // COUNTE_07
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("COUNTE_07")
        // COUNTE_08
        if ((counterparty.priority ?: 0) > 20) add("COUNTE_08")
        // COUNTE_09
        if ((counterparty.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("COUNTE_09")
        // COUNTE_10
        if ((counterparty.term ?: 0) > 35) add("COUNTE_10")
        // COUNTE_11
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("COUNTE_11")
        // COUNTE_12
        if ((counterparty.score ?: 0) >= 11) add("COUNTE_12")
        // COUNTE_13
        if ((counterparty.attempts ?: 0) > 24) add("COUNTE_13")
        // COUNTE_14
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) > BigDecimal("7.83")) add("COUNTE_14")
        // COUNTE_15
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("COUNTE_15")
        // COUNTE_16
        if ((counterparty.priority ?: 0) < 32) add("COUNTE_16")
        // COUNTE_17
        if ((counterparty.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("COUNTE_17")
        // COUNTE_18
        if ((counterparty.term ?: 0) > 11) add("COUNTE_18")
        // COUNTE_19
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("COUNTE_19")
        // COUNTE_20
        if ((counterparty.score ?: 0) > 35) add("COUNTE_20")
        // COUNTE_21
        if ((counterparty.attempts ?: 0) > 9) add("COUNTE_21")
        // COUNTE_22
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("23.29")) add("COUNTE_22")
    }
}
