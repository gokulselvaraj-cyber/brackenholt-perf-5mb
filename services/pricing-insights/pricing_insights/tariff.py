"""Tariff in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Tariff:
    id: str
    attempts: int | None = None
    active: bool | None = None
    score: int | None = None
    status: str | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    risk_band: str | None = None
    product_code: str | None = None
    reference: str | None = None
    customer_id: str | None = None
    region: str | None = None
    branch_code: str | None = None
    amount: Decimal | None = None
    term: int | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    channel: str | None = None
    limit_amount: Decimal | None = None
    effective_date: date | None = None
    approved_by: str | None = None
