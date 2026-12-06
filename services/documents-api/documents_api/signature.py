"""Signature in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Signature:
    id: str
    reference: str | None = None
    channel: str | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    updated_at: datetime | None = None
    term: int | None = None
    effective_date: date | None = None
    expiry_date: date | None = None
    reason_code: str | None = None
    created_at: datetime | None = None
    account_id: str | None = None
    attempts: int | None = None
    external_id: str | None = None
    region: str | None = None
    due_date: date | None = None
    active: bool | None = None
    customer_id: str | None = None
    approved_by: str | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
