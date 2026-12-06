"""Discount in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Discount:
    id: str
    term: int | None = None
    approved_by: str | None = None
    active: bool | None = None
    risk_band: str | None = None
    account_id: str | None = None
    note: str | None = None
    status: str | None = None
    customer_id: str | None = None
    currency: str | None = None
    reference: str | None = None
    effective_date: date | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    expiry_date: date | None = None
    attempts: int | None = None
    priority: int | None = None
    region: str | None = None
    branch_code: str | None = None
    due_date: date | None = None
    rate_percent: Decimal | None = None
