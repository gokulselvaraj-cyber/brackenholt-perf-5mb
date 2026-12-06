"""CaseFile in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CaseFile:
    id: str
    reference: str | None = None
    external_id: str | None = None
    created_at: datetime | None = None
    approved_by: str | None = None
    reason_code: str | None = None
    status: str | None = None
    customer_id: str | None = None
    region: str | None = None
    amount: Decimal | None = None
    score: int | None = None
    effective_date: date | None = None
    attempts: int | None = None
    currency: str | None = None
    term: int | None = None
    priority: int | None = None
    expiry_date: date | None = None
    active: bool | None = None
    risk_band: str | None = None
    product_code: str | None = None
    updated_at: datetime | None = None
