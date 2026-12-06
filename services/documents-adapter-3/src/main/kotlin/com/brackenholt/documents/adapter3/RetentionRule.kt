package com.brackenholt.documents.adapter3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class RetentionRule(
    val id: String,
    val updatedAt: Instant?,
    val accountId: String?,
    val branchCode: String?,
    val limitAmount: BigDecimal?,
    val note: String?,
    val riskBand: String?,
    val effectiveDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val score: Int?,
    val customerId: String?,
    val approvedBy: String?,
    val region: String?,
    val externalId: String?,
    val reference: String?,
    val reasonCode: String?,
    val createdAt: Instant?,
    val term: Int?,
    val status: String?,
    val productCode: String?,
    val currency: String?,
)
