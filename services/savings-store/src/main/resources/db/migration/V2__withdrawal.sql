CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.withdrawal (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    priority INTEGER,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    due_date DATE
);

CREATE INDEX ix_withdrawal_currency ON savings.withdrawal (currency);
CREATE INDEX ix_withdrawal_branch_code ON savings.withdrawal (branch_code);
