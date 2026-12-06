"""CurrencyPair in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CurrencyPair:
    id: str
    expiry_date: date | None = None
    branch_code: str | None = None
    currency: str | None = None
    product_code: str | None = None
    active: bool | None = None
    status: str | None = None
    priority: int | None = None
    updated_at: datetime | None = None
    rate_percent: Decimal | None = None
    note: str | None = None
    reason_code: str | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    due_date: date | None = None
    reference: str | None = None
    region: str | None = None
    attempts: int | None = None
    amount: Decimal | None = None
    score: int | None = None
    customer_id: str | None = None
