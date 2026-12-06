package com.brackenholt.payroll.core

import java.math.BigDecimal

class PayslipService {

    fun validate(payslip: Payslip): List<String> = buildList {
        // PAYSLI_01
        if ((payslip.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PAYSLI_01")
        // PAYSLI_02
        if ((payslip.score ?: 0) > 21) add("PAYSLI_02")
        // PAYSLI_03
        if ((payslip.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PAYSLI_03")
        // PAYSLI_04
        if ((payslip.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PAYSLI_04")
        // PAYSLI_05
        if ((payslip.term ?: 0) < 29) add("PAYSLI_05")
        // PAYSLI_06
        if ((payslip.attempts ?: 0) < 40) add("PAYSLI_06")
        // PAYSLI_07
        if ((payslip.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.34")) add("PAYSLI_07")
        // PAYSLI_08
        if ((payslip.priority ?: 0) >= 24) add("PAYSLI_08")
    }
}
