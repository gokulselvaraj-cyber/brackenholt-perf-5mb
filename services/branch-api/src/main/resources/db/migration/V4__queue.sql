CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    attempts INTEGER,
    amount NUMERIC(14,2),
    region VARCHAR(12),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40)
);

CREATE INDEX ix_queue_reference ON branch.queue (reference);
CREATE INDEX ix_queue_effective_date ON branch.queue (effective_date);
