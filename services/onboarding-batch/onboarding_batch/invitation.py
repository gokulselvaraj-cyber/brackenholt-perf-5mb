"""Invitation in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Invitation:
    id: str
    attempts: int | None = None
    updated_at: datetime | None = None
    due_date: date | None = None
    effective_date: date | None = None
    channel: str | None = None
    risk_band: str | None = None
    reference: str | None = None
    priority: int | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    active: bool | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    reason_code: str | None = None
    note: str | None = None
    customer_id: str | None = None
    score: int | None = None
