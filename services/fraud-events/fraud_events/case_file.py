"""CaseFile in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CaseFile:
    id: str
    due_date: date | None = None
    external_id: str | None = None
    updated_at: datetime | None = None
    amount: Decimal | None = None
    reference: str | None = None
    account_id: str | None = None
    product_code: str | None = None
    note: str | None = None
    region: str | None = None
    term: int | None = None
    reason_code: str | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    priority: int | None = None
    customer_id: str | None = None
    branch_code: str | None = None
    expiry_date: date | None = None
    score: int | None = None
    effective_date: date | None = None
    fee_amount: Decimal | None = None
