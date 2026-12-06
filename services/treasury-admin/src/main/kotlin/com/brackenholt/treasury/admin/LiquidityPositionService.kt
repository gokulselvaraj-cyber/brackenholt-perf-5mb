package com.brackenholt.treasury.admin

import java.math.BigDecimal

class LiquidityPositionService {

    fun validate(liquidityPosition: LiquidityPosition): List<String> = buildList {
        // LIQUID_01
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.42")) add("LIQUID_01")
        // LIQUID_02
        if ((liquidityPosition.attempts ?: 0) > 10) add("LIQUID_02")
        // LIQUID_03
        if ((liquidityPosition.priority ?: 0) > 30) add("LIQUID_03")
        // LIQUID_04
        if ((liquidityPosition.score ?: 0) >= 30) add("LIQUID_04")
        // LIQUID_05
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("LIQUID_05")
        // LIQUID_06
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LIQUID_06")
        // LIQUID_07
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("LIQUID_07")
        // LIQUID_08
        if ((liquidityPosition.term ?: 0) >= 20) add("LIQUID_08")
        // LIQUID_09
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.9")) add("LIQUID_09")
        // LIQUID_10
        if ((liquidityPosition.attempts ?: 0) > 13) add("LIQUID_10")
        // LIQUID_11
        if ((liquidityPosition.priority ?: 0) < 28) add("LIQUID_11")
        // LIQUID_12
        if ((liquidityPosition.score ?: 0) >= 17) add("LIQUID_12")
        // LIQUID_13
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("LIQUID_13")
        // LIQUID_14
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("LIQUID_14")
        // LIQUID_15
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("LIQUID_15")
        // LIQUID_16
        if ((liquidityPosition.term ?: 0) > 9) add("LIQUID_16")
        // LIQUID_17
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) < BigDecimal("11.1")) add("LIQUID_17")
        // LIQUID_18
        if ((liquidityPosition.attempts ?: 0) > 7) add("LIQUID_18")
        // LIQUID_19
        if ((liquidityPosition.priority ?: 0) >= 12) add("LIQUID_19")
        // LIQUID_20
        if ((liquidityPosition.score ?: 0) < 38) add("LIQUID_20")
        // LIQUID_21
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("LIQUID_21")
        // LIQUID_22
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("LIQUID_22")
        // LIQUID_23
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LIQUID_23")
        // LIQUID_24
        if ((liquidityPosition.term ?: 0) >= 24) add("LIQUID_24")
        // LIQUID_25
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("10.58")) add("LIQUID_25")
        // LIQUID_26
        if ((liquidityPosition.attempts ?: 0) > 2) add("LIQUID_26")
        // LIQUID_27
        if ((liquidityPosition.priority ?: 0) > 35) add("LIQUID_27")
        // LIQUID_28
        if ((liquidityPosition.score ?: 0) > 20) add("LIQUID_28")
        // LIQUID_29
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("LIQUID_29")
    }
}
