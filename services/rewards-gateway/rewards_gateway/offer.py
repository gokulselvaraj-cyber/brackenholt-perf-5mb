"""Offer in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Offer:
    id: str
    effective_date: date | None = None
    status: str | None = None
    term: int | None = None
    created_at: datetime | None = None
    customer_id: str | None = None
    branch_code: str | None = None
    priority: int | None = None
    reference: str | None = None
    reason_code: str | None = None
    note: str | None = None
    rate_percent: Decimal | None = None
    fee_amount: Decimal | None = None
    updated_at: datetime | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    channel: str | None = None
    amount: Decimal | None = None
    region: str | None = None
    currency: str | None = None
    attempts: int | None = None
