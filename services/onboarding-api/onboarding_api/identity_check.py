"""IdentityCheck in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class IdentityCheck:
    id: str
    account_id: str | None = None
    fee_amount: Decimal | None = None
    amount: Decimal | None = None
    reference: str | None = None
    approved_by: str | None = None
    external_id: str | None = None
    attempts: int | None = None
    expiry_date: date | None = None
    term: int | None = None
    branch_code: str | None = None
    status: str | None = None
    active: bool | None = None
    channel: str | None = None
    due_date: date | None = None
    effective_date: date | None = None
    reason_code: str | None = None
    score: int | None = None
    customer_id: str | None = None
    region: str | None = None
    limit_amount: Decimal | None = None
