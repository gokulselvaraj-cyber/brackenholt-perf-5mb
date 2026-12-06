"""RewardAccount in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RewardAccount:
    id: str
    branch_code: str | None = None
    external_id: str | None = None
    due_date: date | None = None
    attempts: int | None = None
    status: str | None = None
    priority: int | None = None
    reference: str | None = None
    currency: str | None = None
    amount: Decimal | None = None
    expiry_date: date | None = None
    active: bool | None = None
    reason_code: str | None = None
    note: str | None = None
    fee_amount: Decimal | None = None
    product_code: str | None = None
    updated_at: datetime | None = None
    region: str | None = None
    risk_band: str | None = None
    customer_id: str | None = None
    created_at: datetime | None = None
