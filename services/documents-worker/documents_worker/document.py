"""Document in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Document:
    id: str
    created_at: datetime | None = None
    approved_by: str | None = None
    risk_band: str | None = None
    limit_amount: Decimal | None = None
    attempts: int | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    reason_code: str | None = None
    customer_id: str | None = None
    currency: str | None = None
    account_id: str | None = None
    active: bool | None = None
    branch_code: str | None = None
    priority: int | None = None
    product_code: str | None = None
    effective_date: date | None = None
    term: int | None = None
    due_date: date | None = None
    reference: str | None = None
    external_id: str | None = None
