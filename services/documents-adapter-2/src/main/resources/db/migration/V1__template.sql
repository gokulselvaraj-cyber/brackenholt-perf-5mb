CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    expiry_date DATE,
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    priority INTEGER,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    external_id VARCHAR(40)
);

CREATE INDEX ix_template_expiry_date ON documents.template (expiry_date);
CREATE INDEX ix_template_branch_code ON documents.template (branch_code);
