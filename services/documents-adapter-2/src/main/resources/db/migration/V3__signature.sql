CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    due_date DATE,
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    note VARCHAR(40),
    priority INTEGER,
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    score INTEGER
);

CREATE INDEX ix_signature_reference ON documents.signature (reference);
CREATE INDEX ix_signature_customer_id ON documents.signature (customer_id);
