CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    approved_by VARCHAR(40),
    currency VARCHAR(40)
);

CREATE INDEX ix_resolution_product_code ON disputes.resolution (product_code);
CREATE INDEX ix_resolution_reference ON disputes.resolution (reference);
