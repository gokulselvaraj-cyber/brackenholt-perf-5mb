package com.brackenholt.savings.ops

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Withdrawal(
    val id: String,
    val createdAt: Instant?,
    val region: String?,
    val feeAmount: BigDecimal?,
    val channel: String?,
    val term: Int?,
    val reference: String?,
    val score: Int?,
    val amount: BigDecimal?,
    val approvedBy: String?,
    val currency: String?,
    val reasonCode: String?,
    val riskBand: String?,
    val limitAmount: BigDecimal?,
    val updatedAt: Instant?,
    val priority: Int?,
    val active: Boolean?,
    val productCode: String?,
    val status: String?,
    val branchCode: String?,
    val accountId: String?,
)
