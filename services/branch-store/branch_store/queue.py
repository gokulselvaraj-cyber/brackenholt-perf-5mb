"""Queue in the branch domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Queue:
    id: str
    limit_amount: Decimal | None = None
    channel: str | None = None
    currency: str | None = None
    note: str | None = None
    expiry_date: date | None = None
    approved_by: str | None = None
    external_id: str | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    amount: Decimal | None = None
    attempts: int | None = None
    created_at: datetime | None = None
    account_id: str | None = None
    reference: str | None = None
    updated_at: datetime | None = None
    term: int | None = None
    risk_band: str | None = None
    customer_id: str | None = None
    reason_code: str | None = None
    status: str | None = None
