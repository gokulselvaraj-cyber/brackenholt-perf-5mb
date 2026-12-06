CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    channel VARCHAR(12),
    term INTEGER,
    region VARCHAR(12),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    attempts INTEGER,
    product_code VARCHAR(40),
    priority INTEGER,
    score INTEGER,
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_refund_customer_id ON disputes.refund (customer_id);
CREATE INDEX ix_refund_reference ON disputes.refund (reference);
