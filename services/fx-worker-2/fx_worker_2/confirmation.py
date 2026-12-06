"""Confirmation in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Confirmation:
    id: str
    status: str | None = None
    region: str | None = None
    channel: str | None = None
    note: str | None = None
    amount: Decimal | None = None
    limit_amount: Decimal | None = None
    score: int | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    expiry_date: date | None = None
    effective_date: date | None = None
    attempts: int | None = None
    priority: int | None = None
    active: bool | None = None
    branch_code: str | None = None
    product_code: str | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    rate_percent: Decimal | None = None
    customer_id: str | None = None
