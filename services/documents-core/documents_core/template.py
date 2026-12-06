"""Template in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Template:
    id: str
    branch_code: str | None = None
    reference: str | None = None
    limit_amount: Decimal | None = None
    approved_by: str | None = None
    external_id: str | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    score: int | None = None
    channel: str | None = None
    due_date: date | None = None
    account_id: str | None = None
    status: str | None = None
    customer_id: str | None = None
    attempts: int | None = None
    product_code: str | None = None
    term: int | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    rate_percent: Decimal | None = None
    effective_date: date | None = None
