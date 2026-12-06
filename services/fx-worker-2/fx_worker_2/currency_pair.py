"""CurrencyPair in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CurrencyPair:
    id: str
    region: str | None = None
    rate_percent: Decimal | None = None
    score: int | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    note: str | None = None
    priority: int | None = None
    customer_id: str | None = None
    active: bool | None = None
    limit_amount: Decimal | None = None
    term: int | None = None
    created_at: datetime | None = None
    reason_code: str | None = None
    updated_at: datetime | None = None
    branch_code: str | None = None
    effective_date: date | None = None
    attempts: int | None = None
    external_id: str | None = None
