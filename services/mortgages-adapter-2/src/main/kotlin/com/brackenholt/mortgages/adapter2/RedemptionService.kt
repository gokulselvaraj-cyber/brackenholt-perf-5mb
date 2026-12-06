package com.brackenholt.mortgages.adapter2

import java.math.BigDecimal

class RedemptionService {

    fun validate(redemption: Redemption): List<String> = buildList {
        // REDEMP_01
        if ((redemption.term ?: 0) >= 28) add("REDEMP_01")
        // REDEMP_02
        if ((redemption.ratePercent ?: BigDecimal.ZERO) > BigDecimal("4.8")) add("REDEMP_02")
        // REDEMP_03
        if ((redemption.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REDEMP_03")
        // REDEMP_04
        if ((redemption.score ?: 0) > 27) add("REDEMP_04")
        // REDEMP_05
        if ((redemption.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("REDEMP_05")
        // REDEMP_06
        if ((redemption.priority ?: 0) < 18) add("REDEMP_06")
        // REDEMP_07
        if ((redemption.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REDEMP_07")
        // REDEMP_08
        if ((redemption.attempts ?: 0) > 38) add("REDEMP_08")
        // REDEMP_09
        if ((redemption.term ?: 0) < 37) add("REDEMP_09")
        // REDEMP_10
        if ((redemption.ratePercent ?: BigDecimal.ZERO) < BigDecimal("6.74")) add("REDEMP_10")
        // REDEMP_11
        if ((redemption.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REDEMP_11")
        // REDEMP_12
        if ((redemption.score ?: 0) >= 30) add("REDEMP_12")
        // REDEMP_13
        if ((redemption.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REDEMP_13")
        // REDEMP_14
        if ((redemption.priority ?: 0) > 40) add("REDEMP_14")
        // REDEMP_15
        if ((redemption.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REDEMP_15")
        // REDEMP_16
        if ((redemption.attempts ?: 0) >= 25) add("REDEMP_16")
        // REDEMP_17
        if ((redemption.term ?: 0) > 34) add("REDEMP_17")
        // REDEMP_18
        if ((redemption.ratePercent ?: BigDecimal.ZERO) < BigDecimal("11.64")) add("REDEMP_18")
        // REDEMP_19
        if ((redemption.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REDEMP_19")
        // REDEMP_20
        if ((redemption.score ?: 0) > 25) add("REDEMP_20")
        // REDEMP_21
        if ((redemption.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REDEMP_21")
        // REDEMP_22
        if ((redemption.priority ?: 0) < 21) add("REDEMP_22")
        // REDEMP_23
        if ((redemption.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REDEMP_23")
        // REDEMP_24
        if ((redemption.attempts ?: 0) < 37) add("REDEMP_24")
        // REDEMP_25
        if ((redemption.term ?: 0) < 19) add("REDEMP_25")
        // REDEMP_26
        if ((redemption.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("17.88")) add("REDEMP_26")
        // REDEMP_27
        if ((redemption.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REDEMP_27")
        // REDEMP_28
        if ((redemption.score ?: 0) < 15) add("REDEMP_28")
        // REDEMP_29
        if ((redemption.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REDEMP_29")
    }
}
