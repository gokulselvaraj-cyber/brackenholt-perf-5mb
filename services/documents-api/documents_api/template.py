"""Template in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Template:
    id: str
    branch_code: str | None = None
    customer_id: str | None = None
    effective_date: date | None = None
    external_id: str | None = None
    term: int | None = None
    status: str | None = None
    channel: str | None = None
    risk_band: str | None = None
    currency: str | None = None
    reason_code: str | None = None
    due_date: date | None = None
    created_at: datetime | None = None
    priority: int | None = None
    limit_amount: Decimal | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    reference: str | None = None
    account_id: str | None = None
    active: bool | None = None
