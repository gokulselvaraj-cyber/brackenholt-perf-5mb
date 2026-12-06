CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    note VARCHAR(40),
    amount NUMERIC(14,2),
    priority INTEGER,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    due_date DATE,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    risk_band VARCHAR(12),
    score INTEGER,
    status VARCHAR(12)
);

CREATE INDEX ix_signature_note ON documents.signature (note);
CREATE INDEX ix_signature_account_id ON documents.signature (account_id);
