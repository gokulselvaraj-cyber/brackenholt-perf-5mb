"""Partner in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Partner:
    id: str
    account_id: str | None = None
    score: int | None = None
    expiry_date: date | None = None
    external_id: str | None = None
    channel: str | None = None
    risk_band: str | None = None
    product_code: str | None = None
    due_date: date | None = None
    currency: str | None = None
    fee_amount: Decimal | None = None
    effective_date: date | None = None
    status: str | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    rate_percent: Decimal | None = None
    reference: str | None = None
    note: str | None = None
    limit_amount: Decimal | None = None
    amount: Decimal | None = None
    region: str | None = None
