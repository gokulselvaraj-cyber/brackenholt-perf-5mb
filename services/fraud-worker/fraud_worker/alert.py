"""Alert in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Alert:
    id: str
    reason_code: str | None = None
    product_code: str | None = None
    due_date: date | None = None
    reference: str | None = None
    external_id: str | None = None
    currency: str | None = None
    active: bool | None = None
    region: str | None = None
    effective_date: date | None = None
    priority: int | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    attempts: int | None = None
    rate_percent: Decimal | None = None
    branch_code: str | None = None
    amount: Decimal | None = None
    score: int | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    risk_band: str | None = None
