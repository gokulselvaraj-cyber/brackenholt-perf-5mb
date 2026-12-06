package com.brackenholt.reporting.portal

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Schedule(
    val id: String,
    val approvedBy: String?,
    val reasonCode: String?,
    val createdAt: Instant?,
    val currency: String?,
    val dueDate: LocalDate?,
    val status: String?,
    val effectiveDate: LocalDate?,
    val externalId: String?,
    val score: Int?,
    val feeAmount: BigDecimal?,
    val branchCode: String?,
    val ratePercent: BigDecimal?,
    val attempts: Int?,
    val amount: BigDecimal?,
    val term: Int?,
    val customerId: String?,
    val riskBand: String?,
    val active: Boolean?,
    val note: String?,
    val accountId: String?,
)
