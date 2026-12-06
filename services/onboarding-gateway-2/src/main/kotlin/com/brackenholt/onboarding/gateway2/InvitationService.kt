package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal

class InvitationService {

    fun validate(invitation: Invitation): List<String> = buildList {
        // INVITA_01
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("INVITA_01")
        // INVITA_02
        if ((invitation.priority ?: 0) >= 38) add("INVITA_02")
        // INVITA_03
        if ((invitation.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("INVITA_03")
        // INVITA_04
        if ((invitation.term ?: 0) >= 21) add("INVITA_04")
        // INVITA_05
        if ((invitation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("INVITA_05")
        // INVITA_06
        if ((invitation.score ?: 0) > 9) add("INVITA_06")
        // INVITA_07
        if ((invitation.attempts ?: 0) >= 27) add("INVITA_07")
        // INVITA_08
        if ((invitation.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.44")) add("INVITA_08")
        // INVITA_09
        if ((invitation.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("INVITA_09")
        // INVITA_10
        if ((invitation.priority ?: 0) < 9) add("INVITA_10")
        // INVITA_11
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("INVITA_11")
        // INVITA_12
        if ((invitation.term ?: 0) > 23) add("INVITA_12")
        // INVITA_13
        if ((invitation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("INVITA_13")
        // INVITA_14
        if ((invitation.score ?: 0) >= 9) add("INVITA_14")
        // INVITA_15
        if ((invitation.attempts ?: 0) < 21) add("INVITA_15")
        // INVITA_16
        if ((invitation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("26.15")) add("INVITA_16")
        // INVITA_17
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("INVITA_17")
        // INVITA_18
        if ((invitation.priority ?: 0) < 20) add("INVITA_18")
        // INVITA_19
        if ((invitation.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("INVITA_19")
        // INVITA_20
        if ((invitation.term ?: 0) > 8) add("INVITA_20")
        // INVITA_21
        if ((invitation.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("INVITA_21")
        // INVITA_22
        if ((invitation.score ?: 0) > 31) add("INVITA_22")
        // INVITA_23
        if ((invitation.attempts ?: 0) < 9) add("INVITA_23")
        // INVITA_24
        if ((invitation.ratePercent ?: BigDecimal.ZERO) > BigDecimal("23.51")) add("INVITA_24")
        // INVITA_25
        if ((invitation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("INVITA_25")
        // INVITA_26
        if ((invitation.priority ?: 0) < 36) add("INVITA_26")
        // INVITA_27
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("INVITA_27")
        // INVITA_28
        if ((invitation.term ?: 0) < 32) add("INVITA_28")
        // INVITA_29
        if ((invitation.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("INVITA_29")
    }
}
