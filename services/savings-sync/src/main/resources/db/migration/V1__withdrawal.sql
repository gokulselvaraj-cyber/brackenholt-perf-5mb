CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.withdrawal (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    term INTEGER,
    active BOOLEAN,
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    score INTEGER,
    channel VARCHAR(12),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_withdrawal_expiry_date ON savings.withdrawal (expiry_date);
CREATE INDEX ix_withdrawal_approved_by ON savings.withdrawal (approved_by);
