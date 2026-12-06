"""Template in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Template:
    id: str
    rate_percent: Decimal | None = None
    due_date: date | None = None
    expiry_date: date | None = None
    term: int | None = None
    attempts: int | None = None
    effective_date: date | None = None
    customer_id: str | None = None
    channel: str | None = None
    product_code: str | None = None
    region: str | None = None
    updated_at: datetime | None = None
    external_id: str | None = None
    currency: str | None = None
    note: str | None = None
    account_id: str | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    active: bool | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
