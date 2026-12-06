"""Signature in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Signature:
    id: str
    reason_code: str | None = None
    currency: str | None = None
    effective_date: date | None = None
    external_id: str | None = None
    due_date: date | None = None
    branch_code: str | None = None
    priority: int | None = None
    product_code: str | None = None
    risk_band: str | None = None
    limit_amount: Decimal | None = None
    status: str | None = None
    note: str | None = None
    amount: Decimal | None = None
    account_id: str | None = None
    fee_amount: Decimal | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    customer_id: str | None = None
