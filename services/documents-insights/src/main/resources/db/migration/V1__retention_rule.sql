CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    region VARCHAR(12),
    expiry_date DATE,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_retention_rule_account_id ON documents.retention_rule (account_id);
CREATE INDEX ix_retention_rule_effective_date ON documents.retention_rule (effective_date);
