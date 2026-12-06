CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    account_id VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    region VARCHAR(12),
    status VARCHAR(12)
);

CREATE INDEX ix_premium_account_id ON insurance.premium (account_id);
CREATE INDEX ix_premium_due_date ON insurance.premium (due_date);
