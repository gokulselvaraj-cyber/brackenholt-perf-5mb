"""FxTrade in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class FxTrade:
    id: str
    priority: int | None = None
    updated_at: datetime | None = None
    fee_amount: Decimal | None = None
    customer_id: str | None = None
    risk_band: str | None = None
    due_date: date | None = None
    status: str | None = None
    amount: Decimal | None = None
    region: str | None = None
    note: str | None = None
    rate_percent: Decimal | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    account_id: str | None = None
    effective_date: date | None = None
    approved_by: str | None = None
    channel: str | None = None
    created_at: datetime | None = None
    reference: str | None = None
    term: int | None = None
