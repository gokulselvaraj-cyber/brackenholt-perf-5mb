"""Discount in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Discount:
    id: str
    reference: str | None = None
    channel: str | None = None
    active: bool | None = None
    expiry_date: date | None = None
    score: int | None = None
    term: int | None = None
    note: str | None = None
    customer_id: str | None = None
    reason_code: str | None = None
    attempts: int | None = None
    limit_amount: Decimal | None = None
    region: str | None = None
    updated_at: datetime | None = None
    account_id: str | None = None
    due_date: date | None = None
    priority: int | None = None
    amount: Decimal | None = None
    branch_code: str | None = None
    effective_date: date | None = None
    currency: str | None = None
