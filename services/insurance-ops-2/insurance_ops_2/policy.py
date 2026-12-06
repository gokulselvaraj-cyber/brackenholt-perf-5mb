"""Policy in the insurance domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Policy:
    id: str
    active: bool | None = None
    due_date: date | None = None
    limit_amount: Decimal | None = None
    region: str | None = None
    currency: str | None = None
    risk_band: str | None = None
    channel: str | None = None
    product_code: str | None = None
    external_id: str | None = None
    priority: int | None = None
    fee_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    effective_date: date | None = None
    attempts: int | None = None
    approved_by: str | None = None
    status: str | None = None
    created_at: datetime | None = None
    branch_code: str | None = None
    score: int | None = None
    term: int | None = None
