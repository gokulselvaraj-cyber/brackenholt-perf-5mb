"""PriceBook in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class PriceBook:
    id: str
    effective_date: date | None = None
    external_id: str | None = None
    branch_code: str | None = None
    attempts: int | None = None
    reference: str | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    channel: str | None = None
    region: str | None = None
    term: int | None = None
    fee_amount: Decimal | None = None
    expiry_date: date | None = None
    updated_at: datetime | None = None
    limit_amount: Decimal | None = None
    active: bool | None = None
    created_at: datetime | None = None
    rate_percent: Decimal | None = None
    account_id: str | None = None
    status: str | None = None
    due_date: date | None = None
