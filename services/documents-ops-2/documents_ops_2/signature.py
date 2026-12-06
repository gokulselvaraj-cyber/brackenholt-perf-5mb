"""Signature in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Signature:
    id: str
    effective_date: date | None = None
    due_date: date | None = None
    attempts: int | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    reason_code: str | None = None
    approved_by: str | None = None
    updated_at: datetime | None = None
    external_id: str | None = None
    term: int | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    status: str | None = None
    branch_code: str | None = None
    priority: int | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    currency: str | None = None
    active: bool | None = None
