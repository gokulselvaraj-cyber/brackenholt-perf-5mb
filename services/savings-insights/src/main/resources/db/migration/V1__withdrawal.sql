CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.withdrawal (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    term INTEGER,
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    note VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    due_date DATE,
    effective_date DATE,
    active BOOLEAN,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_withdrawal_currency ON savings.withdrawal (currency);
CREATE INDEX ix_withdrawal_reason_code ON savings.withdrawal (reason_code);
