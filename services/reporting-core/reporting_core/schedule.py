"""Schedule in the reporting domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Schedule:
    id: str
    active: bool | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    score: int | None = None
    currency: str | None = None
    risk_band: str | None = None
    reference: str | None = None
    channel: str | None = None
    updated_at: datetime | None = None
    customer_id: str | None = None
    effective_date: date | None = None
    reason_code: str | None = None
    term: int | None = None
    attempts: int | None = None
    product_code: str | None = None
    due_date: date | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
