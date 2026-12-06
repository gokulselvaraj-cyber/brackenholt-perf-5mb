"""Alert in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Alert:
    id: str
    account_id: str | None = None
    risk_band: str | None = None
    reason_code: str | None = None
    due_date: date | None = None
    external_id: str | None = None
    branch_code: str | None = None
    note: str | None = None
    region: str | None = None
    term: int | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    effective_date: date | None = None
    active: bool | None = None
    customer_id: str | None = None
    priority: int | None = None
    score: int | None = None
    channel: str | None = None
    fee_amount: Decimal | None = None
    status: str | None = None
    approved_by: str | None = None
