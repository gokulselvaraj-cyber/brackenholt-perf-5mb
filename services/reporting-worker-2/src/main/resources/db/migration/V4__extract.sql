CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    attempts INTEGER,
    due_date DATE,
    score INTEGER,
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    priority INTEGER,
    expiry_date DATE,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    active BOOLEAN,
    reference VARCHAR(40),
    term INTEGER
);

CREATE INDEX ix_extract_approved_by ON reporting.extract (approved_by);
CREATE INDEX ix_extract_currency ON reporting.extract (currency);
