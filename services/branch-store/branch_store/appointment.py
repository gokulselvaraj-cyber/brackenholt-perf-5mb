"""Appointment in the branch domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Appointment:
    id: str
    due_date: date | None = None
    rate_percent: Decimal | None = None
    branch_code: str | None = None
    effective_date: date | None = None
    channel: str | None = None
    active: bool | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    amount: Decimal | None = None
    external_id: str | None = None
    updated_at: datetime | None = None
    currency: str | None = None
    customer_id: str | None = None
    note: str | None = None
    product_code: str | None = None
    region: str | None = None
    account_id: str | None = None
    limit_amount: Decimal | None = None
    created_at: datetime | None = None
    status: str | None = None
