"""PayRun in the payroll domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class PayRun:
    id: str
    risk_band: str | None = None
    due_date: date | None = None
    amount: Decimal | None = None
    branch_code: str | None = None
    reason_code: str | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    customer_id: str | None = None
    updated_at: datetime | None = None
    fee_amount: Decimal | None = None
    attempts: int | None = None
    channel: str | None = None
    effective_date: date | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    product_code: str | None = None
    rate_percent: Decimal | None = None
    term: int | None = None
    priority: int | None = None
    active: bool | None = None
