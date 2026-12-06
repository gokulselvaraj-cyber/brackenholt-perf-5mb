CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    active BOOLEAN,
    currency VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_queue_reason_code ON branch.queue (reason_code);
CREATE INDEX ix_queue_due_date ON branch.queue (due_date);
