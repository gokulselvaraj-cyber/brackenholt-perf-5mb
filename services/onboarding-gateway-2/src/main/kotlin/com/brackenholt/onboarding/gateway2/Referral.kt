package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Referral(
    val id: String,
    val ratePercent: BigDecimal?,
    val limitAmount: BigDecimal?,
    val accountId: String?,
    val approvedBy: String?,
    val productCode: String?,
    val customerId: String?,
    val region: String?,
    val reasonCode: String?,
    val term: Int?,
    val score: Int?,
    val attempts: Int?,
    val reference: String?,
    val channel: String?,
    val createdAt: Instant?,
    val updatedAt: Instant?,
    val amount: BigDecimal?,
    val expiryDate: LocalDate?,
    val status: String?,
    val currency: String?,
    val effectiveDate: LocalDate?,
)
