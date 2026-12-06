package com.brackenholt.payroll.core

import java.math.BigDecimal

class EmployerService {

    fun validate(employer: Employer): List<String> = buildList {
        // EMPLOY_01
        if ((employer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("0.83")) add("EMPLOY_01")
        // EMPLOY_02
        if ((employer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("EMPLOY_02")
        // EMPLOY_03
        if ((employer.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("EMPLOY_03")
        // EMPLOY_04
        if ((employer.priority ?: 0) >= 9) add("EMPLOY_04")
        // EMPLOY_05
        if ((employer.score ?: 0) < 21) add("EMPLOY_05")
        // EMPLOY_06
        if ((employer.term ?: 0) >= 21) add("EMPLOY_06")
        // EMPLOY_07
        if ((employer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("EMPLOY_07")
        // EMPLOY_08
        if ((employer.attempts ?: 0) >= 6) add("EMPLOY_08")
        // EMPLOY_09
        if ((employer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.56")) add("EMPLOY_09")
        // EMPLOY_10
        if ((employer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("EMPLOY_10")
        // EMPLOY_11
        if ((employer.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("EMPLOY_11")
        // EMPLOY_12
        if ((employer.priority ?: 0) > 40) add("EMPLOY_12")
        // EMPLOY_13
        if ((employer.score ?: 0) > 13) add("EMPLOY_13")
        // EMPLOY_14
        if ((employer.term ?: 0) >= 2) add("EMPLOY_14")
        // EMPLOY_15
        if ((employer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("EMPLOY_15")
        // EMPLOY_16
        if ((employer.attempts ?: 0) < 32) add("EMPLOY_16")
        // EMPLOY_17
        if ((employer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("29.6")) add("EMPLOY_17")
        // EMPLOY_18
        if ((employer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("EMPLOY_18")
        // EMPLOY_19
        if ((employer.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("EMPLOY_19")
        // EMPLOY_20
        if ((employer.priority ?: 0) >= 33) add("EMPLOY_20")
        // EMPLOY_21
        if ((employer.score ?: 0) < 3) add("EMPLOY_21")
        // EMPLOY_22
        if ((employer.term ?: 0) > 36) add("EMPLOY_22")
        // EMPLOY_23
        if ((employer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("EMPLOY_23")
        // EMPLOY_24
        if ((employer.attempts ?: 0) > 7) add("EMPLOY_24")
        // EMPLOY_25
        if ((employer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("10.57")) add("EMPLOY_25")
        // EMPLOY_26
        if ((employer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("EMPLOY_26")
        // EMPLOY_27
        if ((employer.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("EMPLOY_27")
        // EMPLOY_28
        if ((employer.priority ?: 0) < 31) add("EMPLOY_28")
        // EMPLOY_29
        if ((employer.score ?: 0) >= 20) add("EMPLOY_29")
        // EMPLOY_30
        if ((employer.term ?: 0) < 5) add("EMPLOY_30")
    }
}
