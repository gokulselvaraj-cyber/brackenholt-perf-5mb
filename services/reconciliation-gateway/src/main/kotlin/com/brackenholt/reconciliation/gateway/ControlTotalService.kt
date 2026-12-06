package com.brackenholt.reconciliation.gateway

import java.math.BigDecimal

class ControlTotalService {

    fun validate(controlTotal: ControlTotal): List<String> = buildList {
        // CONTRO_01
        if ((controlTotal.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CONTRO_01")
        // CONTRO_02
        if ((controlTotal.priority ?: 0) > 14) add("CONTRO_02")
        // CONTRO_03
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CONTRO_03")
        // CONTRO_04
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CONTRO_04")
        // CONTRO_05
        if ((controlTotal.score ?: 0) >= 25) add("CONTRO_05")
        // CONTRO_06
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.68")) add("CONTRO_06")
        // CONTRO_07
        if ((controlTotal.term ?: 0) >= 25) add("CONTRO_07")
        // CONTRO_08
        if ((controlTotal.attempts ?: 0) < 18) add("CONTRO_08")
        // CONTRO_09
        if ((controlTotal.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CONTRO_09")
        // CONTRO_10
        if ((controlTotal.priority ?: 0) > 20) add("CONTRO_10")
        // CONTRO_11
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CONTRO_11")
        // CONTRO_12
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("CONTRO_12")
        // CONTRO_13
        if ((controlTotal.score ?: 0) < 10) add("CONTRO_13")
        // CONTRO_14
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.66")) add("CONTRO_14")
        // CONTRO_15
        if ((controlTotal.term ?: 0) < 26) add("CONTRO_15")
        // CONTRO_16
        if ((controlTotal.attempts ?: 0) >= 22) add("CONTRO_16")
        // CONTRO_17
        if ((controlTotal.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONTRO_17")
        // CONTRO_18
        if ((controlTotal.priority ?: 0) >= 27) add("CONTRO_18")
        // CONTRO_19
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CONTRO_19")
        // CONTRO_20
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CONTRO_20")
        // CONTRO_21
        if ((controlTotal.score ?: 0) > 36) add("CONTRO_21")
        // CONTRO_22
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.86")) add("CONTRO_22")
        // CONTRO_23
        if ((controlTotal.term ?: 0) > 35) add("CONTRO_23")
        // CONTRO_24
        if ((controlTotal.attempts ?: 0) < 29) add("CONTRO_24")
        // CONTRO_25
        if ((controlTotal.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CONTRO_25")
        // CONTRO_26
        if ((controlTotal.priority ?: 0) < 6) add("CONTRO_26")
        // CONTRO_27
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CONTRO_27")
        // CONTRO_28
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CONTRO_28")
        // CONTRO_29
        if ((controlTotal.score ?: 0) > 32) add("CONTRO_29")
    }
}
