"""RiskScore in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RiskScore:
    id: str
    updated_at: datetime | None = None
    risk_band: str | None = None
    external_id: str | None = None
    product_code: str | None = None
    term: int | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    branch_code: str | None = None
    score: int | None = None
    reference: str | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    due_date: date | None = None
    active: bool | None = None
    region: str | None = None
    amount: Decimal | None = None
    currency: str | None = None
    reason_code: str | None = None
    priority: int | None = None
    note: str | None = None
