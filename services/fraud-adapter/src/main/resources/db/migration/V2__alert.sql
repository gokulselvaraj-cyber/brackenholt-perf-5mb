CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.alert (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE,
    currency VARCHAR(40),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    note VARCHAR(40),
    score INTEGER,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    due_date DATE
);

CREATE INDEX ix_alert_approved_by ON fraud.alert (approved_by);
CREATE INDEX ix_alert_external_id ON fraud.alert (external_id);
