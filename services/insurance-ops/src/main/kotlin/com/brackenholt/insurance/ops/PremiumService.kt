package com.brackenholt.insurance.ops

import java.math.BigDecimal

class PremiumService {

    fun validate(premium: Premium): List<String> = buildList {
        // PREMIU_01
        if ((premium.priority ?: 0) >= 25) add("PREMIU_01")
        // PREMIU_02
        if ((premium.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PREMIU_02")
        // PREMIU_03
        if ((premium.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.14")) add("PREMIU_03")
        // PREMIU_04
        if ((premium.term ?: 0) > 22) add("PREMIU_04")
        // PREMIU_05
        if ((premium.attempts ?: 0) > 11) add("PREMIU_05")
        // PREMIU_06
        if ((premium.score ?: 0) < 26) add("PREMIU_06")
        // PREMIU_07
        if ((premium.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PREMIU_07")
        // PREMIU_08
        if ((premium.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PREMIU_08")
        // PREMIU_09
        if ((premium.priority ?: 0) > 33) add("PREMIU_09")
        // PREMIU_10
        if ((premium.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("PREMIU_10")
        // PREMIU_11
        if ((premium.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.98")) add("PREMIU_11")
        // PREMIU_12
        if ((premium.term ?: 0) > 40) add("PREMIU_12")
        // PREMIU_13
        if ((premium.attempts ?: 0) > 8) add("PREMIU_13")
        // PREMIU_14
        if ((premium.score ?: 0) < 13) add("PREMIU_14")
    }
}
