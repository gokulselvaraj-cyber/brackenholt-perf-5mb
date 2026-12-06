"""CardLimit in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CardLimit:
    id: str
    channel: str | None = None
    updated_at: datetime | None = None
    risk_band: str | None = None
    score: int | None = None
    created_at: datetime | None = None
    active: bool | None = None
    product_code: str | None = None
    note: str | None = None
    customer_id: str | None = None
    status: str | None = None
    attempts: int | None = None
    rate_percent: Decimal | None = None
    reason_code: str | None = None
    approved_by: str | None = None
    fee_amount: Decimal | None = None
    region: str | None = None
    term: int | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    amount: Decimal | None = None
