"""Partner in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Partner:
    id: str
    effective_date: date | None = None
    approved_by: str | None = None
    score: int | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    external_id: str | None = None
    rate_percent: Decimal | None = None
    term: int | None = None
    active: bool | None = None
    account_id: str | None = None
    channel: str | None = None
    amount: Decimal | None = None
    customer_id: str | None = None
    risk_band: str | None = None
    updated_at: datetime | None = None
    fee_amount: Decimal | None = None
    reason_code: str | None = None
    note: str | None = None
    created_at: datetime | None = None
    attempts: int | None = None
