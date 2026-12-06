package com.brackenholt.reporting.portal

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Extract(
    val id: String,
    val active: Boolean?,
    val customerId: String?,
    val reasonCode: String?,
    val updatedAt: Instant?,
    val dueDate: LocalDate?,
    val productCode: String?,
    val branchCode: String?,
    val approvedBy: String?,
    val expiryDate: LocalDate?,
    val priority: Int?,
    val accountId: String?,
    val limitAmount: BigDecimal?,
    val region: String?,
    val status: String?,
    val effectiveDate: LocalDate?,
    val score: Int?,
    val externalId: String?,
    val reference: String?,
    val currency: String?,
    val note: String?,
)
