"""Document in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Document:
    id: str
    region: str | None = None
    score: int | None = None
    reason_code: str | None = None
    channel: str | None = None
    limit_amount: Decimal | None = None
    updated_at: datetime | None = None
    rate_percent: Decimal | None = None
    priority: int | None = None
    product_code: str | None = None
    created_at: datetime | None = None
    currency: str | None = None
    approved_by: str | None = None
    effective_date: date | None = None
    attempts: int | None = None
    status: str | None = None
    reference: str | None = None
    branch_code: str | None = None
    external_id: str | None = None
    customer_id: str | None = None
    account_id: str | None = None
