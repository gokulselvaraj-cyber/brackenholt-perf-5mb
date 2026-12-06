"""Policy in the insurance domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Policy:
    id: str
    limit_amount: Decimal | None = None
    status: str | None = None
    score: int | None = None
    reference: str | None = None
    fee_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    attempts: int | None = None
    external_id: str | None = None
    account_id: str | None = None
    active: bool | None = None
    priority: int | None = None
    term: int | None = None
    note: str | None = None
    branch_code: str | None = None
    approved_by: str | None = None
    reason_code: str | None = None
    amount: Decimal | None = None
    currency: str | None = None
    effective_date: date | None = None
