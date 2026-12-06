package com.brackenholt.onboarding.gateway2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Applicant(
    val id: String,
    val riskBand: String?,
    val branchCode: String?,
    val externalId: String?,
    val attempts: Int?,
    val customerId: String?,
    val createdAt: Instant?,
    val channel: String?,
    val amount: BigDecimal?,
    val score: Int?,
    val productCode: String?,
    val updatedAt: Instant?,
    val effectiveDate: LocalDate?,
    val note: String?,
    val region: String?,
    val term: Int?,
    val status: String?,
    val dueDate: LocalDate?,
    val active: Boolean?,
    val approvedBy: String?,
    val currency: String?,
)
