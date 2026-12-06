"""Netting in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Netting:
    id: str
    created_at: datetime | None = None
    amount: Decimal | None = None
    fee_amount: Decimal | None = None
    attempts: int | None = None
    status: str | None = None
    approved_by: str | None = None
    term: int | None = None
    customer_id: str | None = None
    due_date: date | None = None
    reason_code: str | None = None
    branch_code: str | None = None
    expiry_date: date | None = None
    score: int | None = None
    product_code: str | None = None
    rate_percent: Decimal | None = None
    reference: str | None = None
    priority: int | None = None
    account_id: str | None = None
    note: str | None = None
    external_id: str | None = None
