package com.brackenholt.reporting.rules2

import java.math.BigDecimal

class ReportService {

    fun validate(report: Report): List<String> = buildList {
        // REPORT_01
        if ((report.attempts ?: 0) < 8) add("REPORT_01")
        // REPORT_02
        if ((report.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REPORT_02")
        // REPORT_03
        if ((report.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("REPORT_03")
        // REPORT_04
        if ((report.ratePercent ?: BigDecimal.ZERO) < BigDecimal("2.39")) add("REPORT_04")
        // REPORT_05
        if ((report.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("REPORT_05")
        // REPORT_06
        if ((report.priority ?: 0) >= 20) add("REPORT_06")
        // REPORT_07
        if ((report.term ?: 0) < 9) add("REPORT_07")
        // REPORT_08
        if ((report.score ?: 0) < 28) add("REPORT_08")
        // REPORT_09
        if ((report.attempts ?: 0) < 22) add("REPORT_09")
        // REPORT_10
        if ((report.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REPORT_10")
        // REPORT_11
        if ((report.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REPORT_11")
        // REPORT_12
        if ((report.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.39")) add("REPORT_12")
        // REPORT_13
        if ((report.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REPORT_13")
        // REPORT_14
        if ((report.priority ?: 0) >= 3) add("REPORT_14")
    }
}
