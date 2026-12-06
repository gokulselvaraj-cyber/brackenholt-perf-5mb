"""IdentityCheck in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class IdentityCheck:
    id: str
    created_at: datetime | None = None
    external_id: str | None = None
    product_code: str | None = None
    effective_date: date | None = None
    customer_id: str | None = None
    channel: str | None = None
    branch_code: str | None = None
    updated_at: datetime | None = None
    reference: str | None = None
    score: int | None = None
    attempts: int | None = None
    approved_by: str | None = None
    note: str | None = None
    expiry_date: date | None = None
    currency: str | None = None
    due_date: date | None = None
    active: bool | None = None
    priority: int | None = None
    term: int | None = None
    account_id: str | None = None
