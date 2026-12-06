"""Redemption in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Redemption:
    id: str
    limit_amount: Decimal | None = None
    term: int | None = None
    approved_by: str | None = None
    updated_at: datetime | None = None
    score: int | None = None
    product_code: str | None = None
    created_at: datetime | None = None
    reason_code: str | None = None
    rate_percent: Decimal | None = None
    expiry_date: date | None = None
    fee_amount: Decimal | None = None
    status: str | None = None
    external_id: str | None = None
    risk_band: str | None = None
    amount: Decimal | None = None
    note: str | None = None
    region: str | None = None
    currency: str | None = None
    channel: str | None = None
    account_id: str | None = None
