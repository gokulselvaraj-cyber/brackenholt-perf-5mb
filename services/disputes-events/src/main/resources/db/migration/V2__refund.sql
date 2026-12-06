CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    score INTEGER,
    amount NUMERIC(14,2),
    effective_date DATE,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    currency VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    status VARCHAR(12),
    attempts INTEGER
);

CREATE INDEX ix_refund_effective_date ON disputes.refund (effective_date);
CREATE INDEX ix_refund_branch_code ON disputes.refund (branch_code);
