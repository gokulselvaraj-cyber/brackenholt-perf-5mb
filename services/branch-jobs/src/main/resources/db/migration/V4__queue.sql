CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    attempts INTEGER,
    expiry_date DATE,
    score INTEGER,
    external_id VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40)
);

CREATE INDEX ix_queue_expiry_date ON branch.queue (expiry_date);
CREATE INDEX ix_queue_external_id ON branch.queue (external_id);
