"""Branch in the branch domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Branch:
    id: str
    external_id: str | None = None
    term: int | None = None
    rate_percent: Decimal | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    status: str | None = None
    region: str | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    active: bool | None = None
    customer_id: str | None = None
    amount: Decimal | None = None
    currency: str | None = None
    reference: str | None = None
    updated_at: datetime | None = None
    reason_code: str | None = None
    attempts: int | None = None
    created_at: datetime | None = None
    priority: int | None = None
