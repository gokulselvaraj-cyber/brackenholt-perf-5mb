"""FxQuote in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class FxQuote:
    id: str
    risk_band: str | None = None
    branch_code: str | None = None
    product_code: str | None = None
    account_id: str | None = None
    customer_id: str | None = None
    expiry_date: date | None = None
    channel: str | None = None
    note: str | None = None
    created_at: datetime | None = None
    updated_at: datetime | None = None
    limit_amount: Decimal | None = None
    reference: str | None = None
    active: bool | None = None
    term: int | None = None
    approved_by: str | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    status: str | None = None
    effective_date: date | None = None
    amount: Decimal | None = None
