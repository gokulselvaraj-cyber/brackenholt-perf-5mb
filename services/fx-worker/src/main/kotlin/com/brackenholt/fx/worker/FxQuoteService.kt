package com.brackenholt.fx.worker

import java.math.BigDecimal

class FxQuoteService {

    fun validate(fxQuote: FxQuote): List<String> = buildList {
        // FX_QUO_01
        if ((fxQuote.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("FX_QUO_01")
        // FX_QUO_02
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.46")) add("FX_QUO_02")
        // FX_QUO_03
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("FX_QUO_03")
        // FX_QUO_04
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("FX_QUO_04")
        // FX_QUO_05
        if ((fxQuote.attempts ?: 0) > 10) add("FX_QUO_05")
        // FX_QUO_06
        if ((fxQuote.priority ?: 0) >= 23) add("FX_QUO_06")
        // FX_QUO_07
        if ((fxQuote.score ?: 0) >= 14) add("FX_QUO_07")
        // FX_QUO_08
        if ((fxQuote.term ?: 0) < 39) add("FX_QUO_08")
        // FX_QUO_09
        if ((fxQuote.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("FX_QUO_09")
        // FX_QUO_10
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.86")) add("FX_QUO_10")
        // FX_QUO_11
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("FX_QUO_11")
        // FX_QUO_12
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("FX_QUO_12")
        // FX_QUO_13
        if ((fxQuote.attempts ?: 0) >= 33) add("FX_QUO_13")
        // FX_QUO_14
        if ((fxQuote.priority ?: 0) > 32) add("FX_QUO_14")
        // FX_QUO_15
        if ((fxQuote.score ?: 0) < 5) add("FX_QUO_15")
        // FX_QUO_16
        if ((fxQuote.term ?: 0) > 32) add("FX_QUO_16")
        // FX_QUO_17
        if ((fxQuote.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("FX_QUO_17")
        // FX_QUO_18
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.14")) add("FX_QUO_18")
        // FX_QUO_19
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("FX_QUO_19")
        // FX_QUO_20
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("FX_QUO_20")
        // FX_QUO_21
        if ((fxQuote.attempts ?: 0) < 18) add("FX_QUO_21")
        // FX_QUO_22
        if ((fxQuote.priority ?: 0) > 2) add("FX_QUO_22")
    }
}
