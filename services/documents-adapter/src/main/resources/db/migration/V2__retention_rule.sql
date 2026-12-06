CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    priority INTEGER,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    term INTEGER,
    status VARCHAR(12),
    due_date DATE,
    channel VARCHAR(12),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_retention_rule_approved_by ON documents.retention_rule (approved_by);
CREATE INDEX ix_retention_rule_reason_code ON documents.retention_rule (reason_code);
