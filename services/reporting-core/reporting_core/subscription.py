"""Subscription in the reporting domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Subscription:
    id: str
    due_date: date | None = None
    branch_code: str | None = None
    limit_amount: Decimal | None = None
    channel: str | None = None
    active: bool | None = None
    customer_id: str | None = None
    rate_percent: Decimal | None = None
    external_id: str | None = None
    approved_by: str | None = None
    attempts: int | None = None
    expiry_date: date | None = None
    updated_at: datetime | None = None
    term: int | None = None
    account_id: str | None = None
    priority: int | None = None
    fee_amount: Decimal | None = None
    product_code: str | None = None
    reason_code: str | None = None
    created_at: datetime | None = None
    currency: str | None = None
