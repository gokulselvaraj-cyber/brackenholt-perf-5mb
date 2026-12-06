"""CashDrawer in the branch domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CashDrawer:
    id: str
    branch_code: str | None = None
    reason_code: str | None = None
    product_code: str | None = None
    effective_date: date | None = None
    account_id: str | None = None
    limit_amount: Decimal | None = None
    customer_id: str | None = None
    currency: str | None = None
    term: int | None = None
    attempts: int | None = None
    due_date: date | None = None
    risk_band: str | None = None
    updated_at: datetime | None = None
    priority: int | None = None
    fee_amount: Decimal | None = None
    expiry_date: date | None = None
    status: str | None = None
    approved_by: str | None = None
    rate_percent: Decimal | None = None
    created_at: datetime | None = None
