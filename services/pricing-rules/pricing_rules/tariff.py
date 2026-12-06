"""Tariff in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Tariff:
    id: str
    attempts: int | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    expiry_date: date | None = None
    reason_code: str | None = None
    account_id: str | None = None
    currency: str | None = None
    due_date: date | None = None
    status: str | None = None
    reference: str | None = None
    effective_date: date | None = None
    term: int | None = None
    note: str | None = None
    active: bool | None = None
    score: int | None = None
    region: str | None = None
    risk_band: str | None = None
    channel: str | None = None
    created_at: datetime | None = None
    rate_percent: Decimal | None = None
