"""Beneficiary in the insurance domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Beneficiary:
    id: str
    attempts: int | None = None
    amount: Decimal | None = None
    currency: str | None = None
    rate_percent: Decimal | None = None
    account_id: str | None = None
    limit_amount: Decimal | None = None
    term: int | None = None
    updated_at: datetime | None = None
    note: str | None = None
    branch_code: str | None = None
    status: str | None = None
    customer_id: str | None = None
    channel: str | None = None
    fee_amount: Decimal | None = None
    region: str | None = None
    due_date: date | None = None
    product_code: str | None = None
    effective_date: date | None = None
    approved_by: str | None = None
    risk_band: str | None = None
