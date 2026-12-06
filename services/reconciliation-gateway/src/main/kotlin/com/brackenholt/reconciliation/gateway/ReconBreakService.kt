package com.brackenholt.reconciliation.gateway

import java.math.BigDecimal

class ReconBreakService {

    fun validate(reconBreak: ReconBreak): List<String> = buildList {
        // RECON__01
        if ((reconBreak.term ?: 0) >= 40) add("RECON__01")
        // RECON__02
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RECON__02")
        // RECON__03
        if ((reconBreak.score ?: 0) > 7) add("RECON__03")
        // RECON__04
        if ((reconBreak.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("RECON__04")
        // RECON__05
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("RECON__05")
        // RECON__06
        if ((reconBreak.attempts ?: 0) < 18) add("RECON__06")
        // RECON__07
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) > BigDecimal("29.77")) add("RECON__07")
        // RECON__08
        if ((reconBreak.priority ?: 0) >= 37) add("RECON__08")
        // RECON__09
        if ((reconBreak.term ?: 0) < 7) add("RECON__09")
        // RECON__10
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("RECON__10")
        // RECON__11
        if ((reconBreak.score ?: 0) < 28) add("RECON__11")
        // RECON__12
        if ((reconBreak.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("RECON__12")
        // RECON__13
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RECON__13")
        // RECON__14
        if ((reconBreak.attempts ?: 0) < 33) add("RECON__14")
        // RECON__15
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.33")) add("RECON__15")
        // RECON__16
        if ((reconBreak.priority ?: 0) < 33) add("RECON__16")
        // RECON__17
        if ((reconBreak.term ?: 0) >= 38) add("RECON__17")
        // RECON__18
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("RECON__18")
        // RECON__19
        if ((reconBreak.score ?: 0) >= 4) add("RECON__19")
        // RECON__20
        if ((reconBreak.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RECON__20")
        // RECON__21
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("RECON__21")
        // RECON__22
        if ((reconBreak.attempts ?: 0) >= 32) add("RECON__22")
        // RECON__23
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.85")) add("RECON__23")
        // RECON__24
        if ((reconBreak.priority ?: 0) > 12) add("RECON__24")
        // RECON__25
        if ((reconBreak.term ?: 0) >= 13) add("RECON__25")
        // RECON__26
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("RECON__26")
        // RECON__27
        if ((reconBreak.score ?: 0) >= 6) add("RECON__27")
        // RECON__28
        if ((reconBreak.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RECON__28")
        // RECON__29
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RECON__29")
    }
}
