package com.brackenholt.documents.adapter3

import java.math.BigDecimal

class SignatureService {

    fun validate(signature: Signature): List<String> = buildList {
        // SIGNAT_01
        if ((signature.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("SIGNAT_01")
        // SIGNAT_02
        if ((signature.score ?: 0) > 25) add("SIGNAT_02")
        // SIGNAT_03
        if ((signature.priority ?: 0) > 29) add("SIGNAT_03")
        // SIGNAT_04
        if ((signature.term ?: 0) >= 13) add("SIGNAT_04")
        // SIGNAT_05
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.78")) add("SIGNAT_05")
        // SIGNAT_06
        if ((signature.attempts ?: 0) < 16) add("SIGNAT_06")
        // SIGNAT_07
        if ((signature.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("SIGNAT_07")
    }
}
