"""RewardAccount in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RewardAccount:
    id: str
    limit_amount: Decimal | None = None
    priority: int | None = None
    updated_at: datetime | None = None
    status: str | None = None
    note: str | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    region: str | None = None
    score: int | None = None
    currency: str | None = None
    attempts: int | None = None
    channel: str | None = None
    product_code: str | None = None
    amount: Decimal | None = None
    fee_amount: Decimal | None = None
    approved_by: str | None = None
    due_date: date | None = None
    risk_band: str | None = None
    rate_percent: Decimal | None = None
    effective_date: date | None = None
