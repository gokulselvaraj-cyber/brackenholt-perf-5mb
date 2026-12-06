"""Document in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Document:
    id: str
    score: int | None = None
    reference: str | None = None
    active: bool | None = None
    rate_percent: Decimal | None = None
    account_id: str | None = None
    reason_code: str | None = None
    customer_id: str | None = None
    note: str | None = None
    effective_date: date | None = None
    approved_by: str | None = None
    external_id: str | None = None
    status: str | None = None
    due_date: date | None = None
    updated_at: datetime | None = None
    term: int | None = None
    attempts: int | None = None
    currency: str | None = None
    limit_amount: Decimal | None = None
    expiry_date: date | None = None
    risk_band: str | None = None
