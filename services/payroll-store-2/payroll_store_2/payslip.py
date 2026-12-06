"""Payslip in the payroll domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Payslip:
    id: str
    branch_code: str | None = None
    term: int | None = None
    amount: Decimal | None = None
    active: bool | None = None
    currency: str | None = None
    region: str | None = None
    customer_id: str | None = None
    rate_percent: Decimal | None = None
    priority: int | None = None
    created_at: datetime | None = None
    channel: str | None = None
    effective_date: date | None = None
    limit_amount: Decimal | None = None
    score: int | None = None
    account_id: str | None = None
    due_date: date | None = None
    product_code: str | None = None
    reference: str | None = None
    note: str | None = None
    approved_by: str | None = None
