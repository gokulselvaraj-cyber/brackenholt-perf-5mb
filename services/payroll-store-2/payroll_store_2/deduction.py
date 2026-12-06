"""Deduction in the payroll domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Deduction:
    id: str
    priority: int | None = None
    approved_by: str | None = None
    reference: str | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    created_at: datetime | None = None
    external_id: str | None = None
    limit_amount: Decimal | None = None
    due_date: date | None = None
    active: bool | None = None
    attempts: int | None = None
    effective_date: date | None = None
    fee_amount: Decimal | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    currency: str | None = None
    product_code: str | None = None
    status: str | None = None
    amount: Decimal | None = None
    region: str | None = None
