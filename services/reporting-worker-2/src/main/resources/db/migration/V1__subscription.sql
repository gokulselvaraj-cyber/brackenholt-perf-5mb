CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    reference VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    attempts INTEGER,
    status VARCHAR(12),
    reason_code VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    region VARCHAR(12)
);

CREATE INDEX ix_subscription_expiry_date ON reporting.subscription (expiry_date);
CREATE INDEX ix_subscription_reference ON reporting.subscription (reference);
