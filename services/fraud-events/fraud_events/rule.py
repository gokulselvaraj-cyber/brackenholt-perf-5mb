"""Rule in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Rule:
    id: str
    region: str | None = None
    expiry_date: date | None = None
    updated_at: datetime | None = None
    reference: str | None = None
    reason_code: str | None = None
    customer_id: str | None = None
    term: int | None = None
    account_id: str | None = None
    channel: str | None = None
    approved_by: str | None = None
    status: str | None = None
    created_at: datetime | None = None
    score: int | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    limit_amount: Decimal | None = None
    effective_date: date | None = None
    branch_code: str | None = None
    active: bool | None = None
    external_id: str | None = None
