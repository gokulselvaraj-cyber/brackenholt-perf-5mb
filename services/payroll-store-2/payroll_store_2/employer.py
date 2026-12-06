"""Employer in the payroll domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Employer:
    id: str
    customer_id: str | None = None
    attempts: int | None = None
    status: str | None = None
    risk_band: str | None = None
    product_code: str | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    reference: str | None = None
    account_id: str | None = None
    updated_at: datetime | None = None
    region: str | None = None
    note: str | None = None
    expiry_date: date | None = None
    channel: str | None = None
    due_date: date | None = None
    branch_code: str | None = None
    amount: Decimal | None = None
    score: int | None = None
    rate_percent: Decimal | None = None
    external_id: str | None = None
