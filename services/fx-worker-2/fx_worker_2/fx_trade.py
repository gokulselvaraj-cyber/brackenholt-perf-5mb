"""FxTrade in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class FxTrade:
    id: str
    active: bool | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    channel: str | None = None
    term: int | None = None
    customer_id: str | None = None
    region: str | None = None
    reference: str | None = None
    product_code: str | None = None
    note: str | None = None
    approved_by: str | None = None
    rate_percent: Decimal | None = None
    risk_band: str | None = None
    updated_at: datetime | None = None
    attempts: int | None = None
    amount: Decimal | None = None
    currency: str | None = None
    priority: int | None = None
    expiry_date: date | None = None
    limit_amount: Decimal | None = None
