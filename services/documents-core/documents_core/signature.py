"""Signature in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Signature:
    id: str
    priority: int | None = None
    created_at: datetime | None = None
    rate_percent: Decimal | None = None
    score: int | None = None
    due_date: date | None = None
    region: str | None = None
    risk_band: str | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    branch_code: str | None = None
    channel: str | None = None
    status: str | None = None
    reference: str | None = None
    amount: Decimal | None = None
    currency: str | None = None
    note: str | None = None
    approved_by: str | None = None
    attempts: int | None = None
    active: bool | None = None
    account_id: str | None = None
