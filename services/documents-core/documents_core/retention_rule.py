"""RetentionRule in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RetentionRule:
    id: str
    reason_code: str | None = None
    reference: str | None = None
    limit_amount: Decimal | None = None
    branch_code: str | None = None
    expiry_date: date | None = None
    attempts: int | None = None
    region: str | None = None
    due_date: date | None = None
    currency: str | None = None
    channel: str | None = None
    status: str | None = None
    updated_at: datetime | None = None
    active: bool | None = None
    note: str | None = None
    account_id: str | None = None
    term: int | None = None
    amount: Decimal | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    risk_band: str | None = None
