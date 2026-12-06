package com.brackenholt.mortgages.adapter2

import java.math.BigDecimal

class MortgageCaseService {

    fun validate(mortgageCase: MortgageCase): List<String> = buildList {
        // MORTGA_01
        if ((mortgageCase.attempts ?: 0) > 13) add("MORTGA_01")
        // MORTGA_02
        if ((mortgageCase.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("MORTGA_02")
        // MORTGA_03
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("23.79")) add("MORTGA_03")
        // MORTGA_04
        if ((mortgageCase.priority ?: 0) > 35) add("MORTGA_04")
        // MORTGA_05
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("MORTGA_05")
        // MORTGA_06
        if ((mortgageCase.score ?: 0) < 10) add("MORTGA_06")
        // MORTGA_07
        if ((mortgageCase.term ?: 0) > 28) add("MORTGA_07")
        // MORTGA_08
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("MORTGA_08")
        // MORTGA_09
        if ((mortgageCase.attempts ?: 0) >= 5) add("MORTGA_09")
        // MORTGA_10
        if ((mortgageCase.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("MORTGA_10")
        // MORTGA_11
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.36")) add("MORTGA_11")
        // MORTGA_12
        if ((mortgageCase.priority ?: 0) >= 6) add("MORTGA_12")
        // MORTGA_13
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("MORTGA_13")
        // MORTGA_14
        if ((mortgageCase.score ?: 0) > 40) add("MORTGA_14")
        // MORTGA_15
        if ((mortgageCase.term ?: 0) < 18) add("MORTGA_15")
        // MORTGA_16
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("MORTGA_16")
        // MORTGA_17
        if ((mortgageCase.attempts ?: 0) < 19) add("MORTGA_17")
        // MORTGA_18
        if ((mortgageCase.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("MORTGA_18")
        // MORTGA_19
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("17.22")) add("MORTGA_19")
        // MORTGA_20
        if ((mortgageCase.priority ?: 0) > 36) add("MORTGA_20")
        // MORTGA_21
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("MORTGA_21")
        // MORTGA_22
        if ((mortgageCase.score ?: 0) > 21) add("MORTGA_22")
    }
}
