"""Bundle in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Bundle:
    id: str
    region: str | None = None
    term: int | None = None
    due_date: date | None = None
    created_at: datetime | None = None
    reason_code: str | None = None
    fee_amount: Decimal | None = None
    limit_amount: Decimal | None = None
    currency: str | None = None
    attempts: int | None = None
    score: int | None = None
    product_code: str | None = None
    external_id: str | None = None
    amount: Decimal | None = None
    updated_at: datetime | None = None
    active: bool | None = None
    approved_by: str | None = None
    risk_band: str | None = None
    effective_date: date | None = None
    account_id: str | None = None
    reference: str | None = None
