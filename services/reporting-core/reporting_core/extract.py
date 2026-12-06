"""Extract in the reporting domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Extract:
    id: str
    product_code: str | None = None
    effective_date: date | None = None
    status: str | None = None
    term: int | None = None
    note: str | None = None
    limit_amount: Decimal | None = None
    region: str | None = None
    channel: str | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    currency: str | None = None
    active: bool | None = None
    external_id: str | None = None
    rate_percent: Decimal | None = None
    branch_code: str | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    amount: Decimal | None = None
    updated_at: datetime | None = None
    customer_id: str | None = None
