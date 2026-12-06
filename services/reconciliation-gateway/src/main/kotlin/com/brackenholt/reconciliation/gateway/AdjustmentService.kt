package com.brackenholt.reconciliation.gateway

import java.math.BigDecimal

class AdjustmentService {

    fun validate(adjustment: Adjustment): List<String> = buildList {
        // ADJUST_01
        if ((adjustment.term ?: 0) < 13) add("ADJUST_01")
        // ADJUST_02
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("ADJUST_02")
        // ADJUST_03
        if ((adjustment.priority ?: 0) < 37) add("ADJUST_03")
        // ADJUST_04
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("20.56")) add("ADJUST_04")
        // ADJUST_05
        if ((adjustment.attempts ?: 0) < 4) add("ADJUST_05")
        // ADJUST_06
        if ((adjustment.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ADJUST_06")
        // ADJUST_07
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADJUST_07")
        // ADJUST_08
        if ((adjustment.score ?: 0) >= 18) add("ADJUST_08")
        // ADJUST_09
        if ((adjustment.term ?: 0) >= 25) add("ADJUST_09")
        // ADJUST_10
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ADJUST_10")
        // ADJUST_11
        if ((adjustment.priority ?: 0) > 13) add("ADJUST_11")
        // ADJUST_12
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.93")) add("ADJUST_12")
        // ADJUST_13
        if ((adjustment.attempts ?: 0) >= 20) add("ADJUST_13")
        // ADJUST_14
        if ((adjustment.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADJUST_14")
        // ADJUST_15
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("ADJUST_15")
    }
}
