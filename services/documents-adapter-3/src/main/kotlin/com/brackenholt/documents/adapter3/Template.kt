package com.brackenholt.documents.adapter3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Template(
    val id: String,
    val productCode: String?,
    val score: Int?,
    val ratePercent: BigDecimal?,
    val externalId: String?,
    val reasonCode: String?,
    val channel: String?,
    val region: String?,
    val effectiveDate: LocalDate?,
    val createdAt: Instant?,
    val note: String?,
    val limitAmount: BigDecimal?,
    val status: String?,
    val amount: BigDecimal?,
    val customerId: String?,
    val updatedAt: Instant?,
    val priority: Int?,
    val feeAmount: BigDecimal?,
    val currency: String?,
    val branchCode: String?,
    val term: Int?,
)
