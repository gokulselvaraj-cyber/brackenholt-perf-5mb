CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.branch (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    due_date DATE,
    expiry_date DATE,
    channel VARCHAR(12),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_branch_reference ON branch.branch (reference);
CREATE INDEX ix_branch_reason_code ON branch.branch (reason_code);
