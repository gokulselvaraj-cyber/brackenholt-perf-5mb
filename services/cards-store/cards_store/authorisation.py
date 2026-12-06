"""Authorisation in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Authorisation:
    id: str
    expiry_date: date | None = None
    effective_date: date | None = None
    limit_amount: Decimal | None = None
    risk_band: str | None = None
    approved_by: str | None = None
    external_id: str | None = None
    attempts: int | None = None
    term: int | None = None
    region: str | None = None
    active: bool | None = None
    currency: str | None = None
    updated_at: datetime | None = None
    rate_percent: Decimal | None = None
    note: str | None = None
    reason_code: str | None = None
    priority: int | None = None
    product_code: str | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    status: str | None = None
