CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    customer_id VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    active BOOLEAN,
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_resolution_reference ON disputes.resolution (reference);
CREATE INDEX ix_resolution_effective_date ON disputes.resolution (effective_date);
