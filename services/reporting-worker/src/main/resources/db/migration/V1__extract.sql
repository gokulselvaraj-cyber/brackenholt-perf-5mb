CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    due_date DATE,
    reason_code VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40)
);

CREATE INDEX ix_extract_reference ON reporting.extract (reference);
CREATE INDEX ix_extract_due_date ON reporting.extract (due_date);
