"""Chargeback in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Chargeback:
    id: str
    status: str | None = None
    limit_amount: Decimal | None = None
    active: bool | None = None
    risk_band: str | None = None
    external_id: str | None = None
    approved_by: str | None = None
    reference: str | None = None
    expiry_date: date | None = None
    currency: str | None = None
    channel: str | None = None
    attempts: int | None = None
    branch_code: str | None = None
    note: str | None = None
    product_code: str | None = None
    due_date: date | None = None
    fee_amount: Decimal | None = None
    score: int | None = None
    account_id: str | None = None
    effective_date: date | None = None
    updated_at: datetime | None = None
