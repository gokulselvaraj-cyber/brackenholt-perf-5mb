CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_retention_rule_customer_id ON documents.retention_rule (customer_id);
CREATE INDEX ix_retention_rule_account_id ON documents.retention_rule (account_id);
