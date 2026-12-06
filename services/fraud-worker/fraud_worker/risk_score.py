"""RiskScore in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RiskScore:
    id: str
    reason_code: str | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    external_id: str | None = None
    status: str | None = None
    note: str | None = None
    branch_code: str | None = None
    currency: str | None = None
    product_code: str | None = None
    score: int | None = None
    region: str | None = None
    due_date: date | None = None
    fee_amount: Decimal | None = None
    approved_by: str | None = None
    active: bool | None = None
    rate_percent: Decimal | None = None
    channel: str | None = None
    reference: str | None = None
    effective_date: date | None = None
