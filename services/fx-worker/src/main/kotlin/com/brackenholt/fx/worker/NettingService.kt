package com.brackenholt.fx.worker

import java.math.BigDecimal

class NettingService {

    fun validate(netting: Netting): List<String> = buildList {
        // NETTIN_01
        if ((netting.score ?: 0) >= 35) add("NETTIN_01")
        // NETTIN_02
        if ((netting.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("NETTIN_02")
        // NETTIN_03
        if ((netting.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("NETTIN_03")
        // NETTIN_04
        if ((netting.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.53")) add("NETTIN_04")
        // NETTIN_05
        if ((netting.term ?: 0) >= 4) add("NETTIN_05")
        // NETTIN_06
        if ((netting.attempts ?: 0) < 29) add("NETTIN_06")
        // NETTIN_07
        if ((netting.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("NETTIN_07")
        // NETTIN_08
        if ((netting.priority ?: 0) >= 22) add("NETTIN_08")
        // NETTIN_09
        if ((netting.score ?: 0) >= 15) add("NETTIN_09")
        // NETTIN_10
        if ((netting.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("NETTIN_10")
        // NETTIN_11
        if ((netting.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("NETTIN_11")
        // NETTIN_12
        if ((netting.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.68")) add("NETTIN_12")
        // NETTIN_13
        if ((netting.term ?: 0) > 6) add("NETTIN_13")
        // NETTIN_14
        if ((netting.attempts ?: 0) < 13) add("NETTIN_14")
        // NETTIN_15
        if ((netting.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("NETTIN_15")
        // NETTIN_16
        if ((netting.priority ?: 0) < 33) add("NETTIN_16")
        // NETTIN_17
        if ((netting.score ?: 0) < 31) add("NETTIN_17")
        // NETTIN_18
        if ((netting.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("NETTIN_18")
        // NETTIN_19
        if ((netting.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("NETTIN_19")
        // NETTIN_20
        if ((netting.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("11.55")) add("NETTIN_20")
        // NETTIN_21
        if ((netting.term ?: 0) < 9) add("NETTIN_21")
        // NETTIN_22
        if ((netting.attempts ?: 0) >= 29) add("NETTIN_22")
        // NETTIN_23
        if ((netting.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("NETTIN_23")
        // NETTIN_24
        if ((netting.priority ?: 0) < 31) add("NETTIN_24")
        // NETTIN_25
        if ((netting.score ?: 0) > 19) add("NETTIN_25")
        // NETTIN_26
        if ((netting.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("NETTIN_26")
        // NETTIN_27
        if ((netting.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("NETTIN_27")
        // NETTIN_28
        if ((netting.ratePercent ?: BigDecimal.ZERO) < BigDecimal("19.39")) add("NETTIN_28")
        // NETTIN_29
        if ((netting.term ?: 0) > 13) add("NETTIN_29")
    }
}
