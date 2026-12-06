CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    expiry_date DATE,
    account_id VARCHAR(40),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_refund_reference ON disputes.refund (reference);
CREATE INDEX ix_refund_branch_code ON disputes.refund (branch_code);
