CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.deposit (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    score INTEGER,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_deposit_due_date ON savings.deposit (due_date);
CREATE INDEX ix_deposit_expiry_date ON savings.deposit (expiry_date);
