package com.brackenholt.insurance.ops

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Policy(
    val id: String,
    val externalId: String?,
    val priority: Int?,
    val customerId: String?,
    val branchCode: String?,
    val riskBand: String?,
    val amount: BigDecimal?,
    val region: String?,
    val limitAmount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val status: String?,
    val score: Int?,
    val term: Int?,
    val accountId: String?,
    val currency: String?,
    val productCode: String?,
    val dueDate: LocalDate?,
    val effectiveDate: LocalDate?,
    val reference: String?,
    val attempts: Int?,
    val note: String?,
)
