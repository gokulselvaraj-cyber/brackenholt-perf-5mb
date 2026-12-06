"""RetentionRule in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RetentionRule:
    id: str
    score: int | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
    fee_amount: Decimal | None = None
    created_at: datetime | None = None
    note: str | None = None
    currency: str | None = None
    product_code: str | None = None
    attempts: int | None = None
    active: bool | None = None
    status: str | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
    expiry_date: date | None = None
    channel: str | None = None
    external_id: str | None = None
    reference: str | None = None
    term: int | None = None
