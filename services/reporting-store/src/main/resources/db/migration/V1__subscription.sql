CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    attempts INTEGER,
    external_id VARCHAR(40),
    active BOOLEAN,
    channel VARCHAR(12),
    priority INTEGER,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    effective_date DATE,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_subscription_branch_code ON reporting.subscription (branch_code);
CREATE INDEX ix_subscription_external_id ON reporting.subscription (external_id);
