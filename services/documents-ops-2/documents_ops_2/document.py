"""Document in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Document:
    id: str
    reason_code: str | None = None
    rate_percent: Decimal | None = None
    approved_by: str | None = None
    account_id: str | None = None
    currency: str | None = None
    priority: int | None = None
    external_id: str | None = None
    effective_date: date | None = None
    customer_id: str | None = None
    reference: str | None = None
    status: str | None = None
    fee_amount: Decimal | None = None
    note: str | None = None
    region: str | None = None
    updated_at: datetime | None = None
    attempts: int | None = None
    amount: Decimal | None = None
    score: int | None = None
    created_at: datetime | None = None
    limit_amount: Decimal | None = None
