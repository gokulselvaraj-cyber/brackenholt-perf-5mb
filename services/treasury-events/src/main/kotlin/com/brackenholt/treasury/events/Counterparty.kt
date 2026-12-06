package com.brackenholt.treasury.events

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Counterparty(
    val id: String,
    val term: Int?,
    val amount: BigDecimal?,
    val branchCode: String?,
    val currency: String?,
    val approvedBy: String?,
    val productCode: String?,
    val dueDate: LocalDate?,
    val reference: String?,
    val feeAmount: BigDecimal?,
    val customerId: String?,
    val channel: String?,
    val ratePercent: BigDecimal?,
    val effectiveDate: LocalDate?,
    val status: String?,
    val expiryDate: LocalDate?,
    val externalId: String?,
    val attempts: Int?,
    val limitAmount: BigDecimal?,
    val riskBand: String?,
    val accountId: String?,
)
