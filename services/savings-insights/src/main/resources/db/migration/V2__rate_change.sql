CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.rate_change (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    score INTEGER,
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_rate_change_customer_id ON savings.rate_change (customer_id);
CREATE INDEX ix_rate_change_account_id ON savings.rate_change (account_id);
