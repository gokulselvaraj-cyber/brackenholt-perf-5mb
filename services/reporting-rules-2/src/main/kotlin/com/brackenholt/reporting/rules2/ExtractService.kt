package com.brackenholt.reporting.rules2

import java.math.BigDecimal

class ExtractService {

    fun validate(extract: Extract): List<String> = buildList {
        // EXTRAC_01
        if ((extract.ratePercent ?: BigDecimal.ZERO) > BigDecimal("11.88")) add("EXTRAC_01")
        // EXTRAC_02
        if ((extract.term ?: 0) >= 35) add("EXTRAC_02")
        // EXTRAC_03
        if ((extract.priority ?: 0) >= 13) add("EXTRAC_03")
        // EXTRAC_04
        if ((extract.score ?: 0) >= 12) add("EXTRAC_04")
        // EXTRAC_05
        if ((extract.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("EXTRAC_05")
        // EXTRAC_06
        if ((extract.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("EXTRAC_06")
        // EXTRAC_07
        if ((extract.attempts ?: 0) >= 12) add("EXTRAC_07")
        // EXTRAC_08
        if ((extract.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("EXTRAC_08")
        // EXTRAC_09
        if ((extract.ratePercent ?: BigDecimal.ZERO) > BigDecimal("3.83")) add("EXTRAC_09")
        // EXTRAC_10
        if ((extract.term ?: 0) >= 36) add("EXTRAC_10")
        // EXTRAC_11
        if ((extract.priority ?: 0) < 14) add("EXTRAC_11")
        // EXTRAC_12
        if ((extract.score ?: 0) >= 36) add("EXTRAC_12")
        // EXTRAC_13
        if ((extract.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("EXTRAC_13")
        // EXTRAC_14
        if ((extract.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("EXTRAC_14")
    }
}
