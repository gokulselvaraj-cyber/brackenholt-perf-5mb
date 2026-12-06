CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    attempts INTEGER,
    term INTEGER,
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    due_date DATE
);

CREATE INDEX ix_dispute_account_id ON disputes.dispute (account_id);
CREATE INDEX ix_dispute_reason_code ON disputes.dispute (reason_code);
