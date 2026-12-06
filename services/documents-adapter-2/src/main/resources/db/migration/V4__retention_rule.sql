CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    external_id VARCHAR(40),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    active BOOLEAN,
    due_date DATE,
    region VARCHAR(12),
    expiry_date DATE,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE
);

CREATE INDEX ix_retention_rule_branch_code ON documents.retention_rule (branch_code);
CREATE INDEX ix_retention_rule_reference ON documents.retention_rule (reference);
