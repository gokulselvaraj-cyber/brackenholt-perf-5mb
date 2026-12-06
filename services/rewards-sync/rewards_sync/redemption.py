"""Redemption in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Redemption:
    id: str
    status: str | None = None
    rate_percent: Decimal | None = None
    term: int | None = None
    priority: int | None = None
    attempts: int | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    due_date: date | None = None
    currency: str | None = None
    effective_date: date | None = None
    limit_amount: Decimal | None = None
    created_at: datetime | None = None
    reason_code: str | None = None
    active: bool | None = None
    account_id: str | None = None
    risk_band: str | None = None
    reference: str | None = None
    region: str | None = None
    approved_by: str | None = None
    product_code: str | None = None
