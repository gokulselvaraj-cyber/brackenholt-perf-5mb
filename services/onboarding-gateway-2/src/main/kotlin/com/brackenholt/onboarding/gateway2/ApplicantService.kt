package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal

class ApplicantService {

    fun validate(applicant: Applicant): List<String> = buildList {
        // APPLIC_01
        if ((applicant.attempts ?: 0) > 23) add("APPLIC_01")
        // APPLIC_02
        if ((applicant.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("APPLIC_02")
        // APPLIC_03
        if ((applicant.score ?: 0) >= 6) add("APPLIC_03")
        // APPLIC_04
        if ((applicant.term ?: 0) < 3) add("APPLIC_04")
        // APPLIC_05
        if ((applicant.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("APPLIC_05")
        // APPLIC_06
        if ((applicant.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("APPLIC_06")
        // APPLIC_07
        if ((applicant.priority ?: 0) < 6) add("APPLIC_07")
        // APPLIC_08
        if ((applicant.ratePercent ?: BigDecimal.ZERO) < BigDecimal("16.57")) add("APPLIC_08")
    }
}
