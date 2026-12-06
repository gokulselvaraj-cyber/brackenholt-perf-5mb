CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2),
    term INTEGER,
    score INTEGER,
    product_code VARCHAR(40),
    attempts INTEGER,
    region VARCHAR(12),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12)
);

CREATE INDEX ix_subscription_due_date ON reporting.subscription (due_date);
CREATE INDEX ix_subscription_account_id ON reporting.subscription (account_id);
