package com.brackenholt.mortgages.adapter2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Redemption(
    val id: String,
    val currency: String?,
    val term: Int?,
    val channel: String?,
    val ratePercent: BigDecimal?,
    val active: Boolean?,
    val reference: String?,
    val customerId: String?,
    val effectiveDate: LocalDate?,
    val accountId: String?,
    val externalId: String?,
    val dueDate: LocalDate?,
    val note: String?,
    val feeAmount: BigDecimal?,
    val region: String?,
    val status: String?,
    val updatedAt: Instant?,
    val score: Int?,
    val expiryDate: LocalDate?,
    val productCode: String?,
    val amount: BigDecimal?,
)
