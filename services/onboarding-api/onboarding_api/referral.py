"""Referral in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Referral:
    id: str
    external_id: str | None = None
    expiry_date: date | None = None
    attempts: int | None = None
    limit_amount: Decimal | None = None
    effective_date: date | None = None
    rate_percent: Decimal | None = None
    region: str | None = None
    priority: int | None = None
    product_code: str | None = None
    branch_code: str | None = None
    reason_code: str | None = None
    status: str | None = None
    currency: str | None = None
    channel: str | None = None
    term: int | None = None
    reference: str | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    note: str | None = None
    fee_amount: Decimal | None = None
