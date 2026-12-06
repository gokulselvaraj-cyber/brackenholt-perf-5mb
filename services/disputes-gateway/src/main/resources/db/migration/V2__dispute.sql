CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    product_code VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    attempts INTEGER,
    reference VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    score INTEGER,
    branch_code VARCHAR(40)
);

CREATE INDEX ix_dispute_product_code ON disputes.dispute (product_code);
CREATE INDEX ix_dispute_due_date ON disputes.dispute (due_date);
