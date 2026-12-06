"""AddressProof in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class AddressProof:
    id: str
    active: bool | None = None
    reason_code: str | None = None
    amount: Decimal | None = None
    branch_code: str | None = None
    fee_amount: Decimal | None = None
    risk_band: str | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    term: int | None = None
    limit_amount: Decimal | None = None
    attempts: int | None = None
    channel: str | None = None
    account_id: str | None = None
    approved_by: str | None = None
    priority: int | None = None
    note: str | None = None
    created_at: datetime | None = None
    status: str | None = None
    product_code: str | None = None
    updated_at: datetime | None = None
