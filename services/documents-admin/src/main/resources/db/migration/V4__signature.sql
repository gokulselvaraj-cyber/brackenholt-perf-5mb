CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    term INTEGER,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    priority INTEGER,
    status VARCHAR(12),
    reference VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_signature_note ON documents.signature (note);
CREATE INDEX ix_signature_due_date ON documents.signature (due_date);
