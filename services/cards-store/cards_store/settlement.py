"""Settlement in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Settlement:
    id: str
    external_id: str | None = None
    due_date: date | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    region: str | None = None
    amount: Decimal | None = None
    currency: str | None = None
    attempts: int | None = None
    expiry_date: date | None = None
    customer_id: str | None = None
    branch_code: str | None = None
    created_at: datetime | None = None
    active: bool | None = None
    rate_percent: Decimal | None = None
    reference: str | None = None
    note: str | None = None
    reason_code: str | None = None
    approved_by: str | None = None
    term: int | None = None
    effective_date: date | None = None
