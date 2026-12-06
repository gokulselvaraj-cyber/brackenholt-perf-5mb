"""PriceBook in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class PriceBook:
    id: str
    approved_by: str | None = None
    term: int | None = None
    priority: int | None = None
    product_code: str | None = None
    due_date: date | None = None
    currency: str | None = None
    created_at: datetime | None = None
    score: int | None = None
    external_id: str | None = None
    reference: str | None = None
    amount: Decimal | None = None
    limit_amount: Decimal | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    channel: str | None = None
    customer_id: str | None = None
    attempts: int | None = None
    branch_code: str | None = None
    region: str | None = None
    note: str | None = None
