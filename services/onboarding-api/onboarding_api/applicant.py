"""Applicant in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Applicant:
    id: str
    risk_band: str | None = None
    account_id: str | None = None
    reference: str | None = None
    status: str | None = None
    expiry_date: date | None = None
    external_id: str | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    score: int | None = None
    amount: Decimal | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    active: bool | None = None
    region: str | None = None
    limit_amount: Decimal | None = None
    fee_amount: Decimal | None = None
    customer_id: str | None = None
    channel: str | None = None
    product_code: str | None = None
    currency: str | None = None
