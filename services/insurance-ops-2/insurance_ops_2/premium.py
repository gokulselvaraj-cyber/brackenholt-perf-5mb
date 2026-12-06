"""Premium in the insurance domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Premium:
    id: str
    effective_date: date | None = None
    branch_code: str | None = None
    attempts: int | None = None
    reference: str | None = None
    account_id: str | None = None
    fee_amount: Decimal | None = None
    amount: Decimal | None = None
    risk_band: str | None = None
    customer_id: str | None = None
    note: str | None = None
    created_at: datetime | None = None
    status: str | None = None
    reason_code: str | None = None
    currency: str | None = None
    approved_by: str | None = None
    external_id: str | None = None
    score: int | None = None
    active: bool | None = None
    channel: str | None = None
    rate_percent: Decimal | None = None
