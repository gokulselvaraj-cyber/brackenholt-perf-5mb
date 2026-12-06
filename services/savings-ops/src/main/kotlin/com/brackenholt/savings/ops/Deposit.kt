package com.brackenholt.savings.ops

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Deposit(
    val id: String,
    val term: Int?,
    val riskBand: String?,
    val productCode: String?,
    val score: Int?,
    val accountId: String?,
    val externalId: String?,
    val customerId: String?,
    val note: String?,
    val region: String?,
    val reasonCode: String?,
    val ratePercent: BigDecimal?,
    val amount: BigDecimal?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val channel: String?,
    val feeAmount: BigDecimal?,
    val createdAt: Instant?,
    val branchCode: String?,
    val effectiveDate: LocalDate?,
    val status: String?,
)
