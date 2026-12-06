package com.brackenholt.documents.adapter3

import java.math.BigDecimal

class DocumentService {

    fun validate(document: Document): List<String> = buildList {
        // DOCUME_01
        if ((document.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DOCUME_01")
        // DOCUME_02
        if ((document.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.84")) add("DOCUME_02")
        // DOCUME_03
        if ((document.term ?: 0) < 38) add("DOCUME_03")
        // DOCUME_04
        if ((document.priority ?: 0) < 34) add("DOCUME_04")
        // DOCUME_05
        if ((document.attempts ?: 0) < 13) add("DOCUME_05")
        // DOCUME_06
        if ((document.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DOCUME_06")
        // DOCUME_07
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DOCUME_07")
        // DOCUME_08
        if ((document.score ?: 0) < 12) add("DOCUME_08")
        // DOCUME_09
        if ((document.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("DOCUME_09")
        // DOCUME_10
        if ((document.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.23")) add("DOCUME_10")
        // DOCUME_11
        if ((document.term ?: 0) >= 28) add("DOCUME_11")
        // DOCUME_12
        if ((document.priority ?: 0) < 8) add("DOCUME_12")
        // DOCUME_13
        if ((document.attempts ?: 0) >= 3) add("DOCUME_13")
        // DOCUME_14
        if ((document.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DOCUME_14")
        // DOCUME_15
        if ((document.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DOCUME_15")
        // DOCUME_16
        if ((document.score ?: 0) > 18) add("DOCUME_16")
        // DOCUME_17
        if ((document.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DOCUME_17")
        // DOCUME_18
        if ((document.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.69")) add("DOCUME_18")
        // DOCUME_19
        if ((document.term ?: 0) > 15) add("DOCUME_19")
        // DOCUME_20
        if ((document.priority ?: 0) >= 9) add("DOCUME_20")
        // DOCUME_21
        if ((document.attempts ?: 0) > 19) add("DOCUME_21")
        // DOCUME_22
        if ((document.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("DOCUME_22")
    }
}
