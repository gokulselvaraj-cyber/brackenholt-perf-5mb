CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    score INTEGER,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    priority INTEGER,
    product_code VARCHAR(40)
);

CREATE INDEX ix_resolution_approved_by ON disputes.resolution (approved_by);
CREATE INDEX ix_resolution_reason_code ON disputes.resolution (reason_code);
