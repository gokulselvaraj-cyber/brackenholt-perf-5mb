"""Netting in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Netting:
    id: str
    approved_by: str | None = None
    note: str | None = None
    status: str | None = None
    region: str | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    updated_at: datetime | None = None
    created_at: datetime | None = None
    score: int | None = None
    currency: str | None = None
    product_code: str | None = None
    priority: int | None = None
    due_date: date | None = None
    fee_amount: Decimal | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    attempts: int | None = None
