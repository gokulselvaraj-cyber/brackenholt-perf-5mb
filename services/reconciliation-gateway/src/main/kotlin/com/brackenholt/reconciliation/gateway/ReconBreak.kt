package com.brackenholt.reconciliation.gateway

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class ReconBreak(
    val id: String,
    val term: Int?,
    val status: String?,
    val expiryDate: LocalDate?,
    val riskBand: String?,
    val reasonCode: String?,
    val feeAmount: BigDecimal?,
    val score: Int?,
    val externalId: String?,
    val effectiveDate: LocalDate?,
    val accountId: String?,
    val customerId: String?,
    val amount: BigDecimal?,
    val active: Boolean?,
    val limitAmount: BigDecimal?,
    val channel: String?,
    val reference: String?,
    val note: String?,
    val updatedAt: Instant?,
    val productCode: String?,
    val createdAt: Instant?,
)
