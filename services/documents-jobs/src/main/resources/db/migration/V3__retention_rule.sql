CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    external_id VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    score INTEGER,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    priority INTEGER
);

CREATE INDEX ix_retention_rule_currency ON documents.retention_rule (currency);
CREATE INDEX ix_retention_rule_branch_code ON documents.retention_rule (branch_code);
